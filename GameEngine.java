public class GameEngine {
    private final Deck deck;
    private final Hand playerHand = new Hand();
    private final Hand dealerHand = new Hand();
    private int roundsLeft;
    private final int minBet;
    private final int maxBet;
    private int balance;
    private int bet;
    private boolean playerTurn;
    private String message = "";

    public GameEngine(GameSettings settings) {
        deck = new Deck(settings.getNumDecks());
        roundsLeft = settings.getRounds();
        minBet = settings.getMinBet();
        maxBet = settings.getMaxBet();
        balance = settings.getStartingBalance();
    }

    public boolean placeBet(int amount) {
        if (amount < minBet || amount > getMaxBet()){
            return false;
        }

        balance -= amount;
        bet = amount;
        message = "";

        playerHand.clear();
        dealerHand.clear();

        playerHand.addCard(deck.draw());
        dealerHand.addCard(deck.draw());
        playerHand.addCard(deck.draw());
        dealerHand.addCard(deck.draw());
        
        playerTurn = true;

        if (playerHand.isBlackjack() || dealerHand.isBlackjack()) {
            endRound();
        }
        return true;
    }

    public void hit() {
        playerHand.addCard(deck.draw());

        if (playerHand.isBust()){
            endRound();
        }
        else if (playerHand.getValue() == 21){
            stand();
        }
    }

    public void stand() { // dealer draws until 17, std casino rule
        while (dealerHand.getValue() < 17) {
            dealerHand.addCard(deck.draw());
        }

        endRound();
    }

    private void endRound() {
        int player = playerHand.getValue();
        int dealer = dealerHand.getValue();

        if (playerHand.isBlackjack() && dealerHand.isBlackjack()) {
            payOut(bet, "Push.");
        }
        else if (playerHand.isBlackjack()) {
            payOut(bet * 5 / 2, "Blackjack!"); // 3:2 payout
        }
        else if (dealerHand.isBlackjack()) {
            payOut(0, "Dealer has Blackjack.");
        }
        else if (playerHand.isBust()) {
            payOut(0, "You bust.");
        }
        else if (dealerHand.isBust()) {
            payOut(bet * 2, "Dealer busts!");
        }
        else if (player > dealer) {
            payOut(bet * 2, "You beat the dealer!");
        }
        else if (player < dealer) {
            payOut(0, "Dealer wins.");
        }
        else {
            payOut(bet, "Push.");
        }

        bet = 0;
        playerTurn = false;
        roundsLeft--;
    }

    private void payOut(int payout, String result) {
        balance += payout;
        int net = payout - bet;

        if (net > 0) {
            message = result + " You win $" + net + ".";
        }
        else if (net < 0) {
            message = result + " You lose $" + -net + ".";
        }
        else {
            message = result + " Your bet is returned.";
        }
    }

    public boolean isPlayerTurn() {
        return playerTurn;
    }

    public boolean isGameOver() {
        return !playerTurn && (roundsLeft <= 0 || balance < minBet);
    }

    public int getBalance() {
        return balance;
    }

    public int getBet() {
        return bet;
    }

    public int getMinBet() {
        return minBet;
    }

    public int getMaxBet() {
        return Math.min(maxBet, balance);
    }

    public int getRoundsLeft() {
        return roundsLeft;
    }

    // result of the last round
    public String getMessage() {
        return message;
    }

    public Hand getPlayerHand() {
        return playerHand;
    }

    public Hand getDealerHand() {
        return dealerHand;
    }
}
