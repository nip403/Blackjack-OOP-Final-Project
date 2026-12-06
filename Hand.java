import java.util.ArrayList;

public class Hand {
    private ArrayList<Card> cards = new ArrayList<>();
    private boolean hasAce;
    private int total;

    public void addCard(Card card) {
        cards.add(card);
        total += Math.min(card.getRank(), 10);

        if (card.getRank() == 1) {
            hasAce = true;
        }
    }

    public Card getCard(int index) {
        return cards.get(index);
    }

    public void clear() {
        cards.clear();
        hasAce = false;
        total = 0;
    }

    // face cards = 10; ace = 11 if not bust else 1
    public int getValue() {
        if (hasAce && total + 10 <= 21) {
            return total + 10;
        }

        return total;
    }

    public boolean isBlackjack() {
        return cards.size() == 2 && getValue() == 21;
    }

    public boolean isBust() {
        return getValue() > 21;
    }

    @Override
    public String toString() {
        String text = "";

        for (Card card : cards) {
            text += card + "  ";
        }
        
        return text.trim();
    }
}
