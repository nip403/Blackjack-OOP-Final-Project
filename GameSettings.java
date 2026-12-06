public class GameSettings { // todo connect to settings gui
    private int rounds = 10;
    private int minBet = 10;
    private int maxBet = 500;
    private int numDecks = 1;
    private int startingBalance = 1000;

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
}
