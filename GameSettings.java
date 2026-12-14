public class GameSettings { // todo connect to settings gui
    private int rounds = 10;
    private int minBet = 10;
    private int maxBet = 500;
    private int numDecks = 1;
    private final int startingBalance = 1000;

    public int getRounds(){
        return rounds;
    }

    public int getMinBet(){
        return minBet;
    }

    public int getMaxBet(){
        return maxBet;
    }

    public int getNumDecks() {
        return numDecks;
    }

    public int getStartingBalance() {
        return startingBalance;
    }

    public void setRounds(int rounds) {
        this.rounds = rounds;
    }

    public void setMinBet(int minBet) {
        this.minBet = minBet;
    }

    public void setMaxBet(int maxBet) {
        this.maxBet = maxBet;
    }

    public void setNumDecks(int numDecks) {
        this.numDecks = numDecks;
    }
}
