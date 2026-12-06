import java.util.ArrayList;
import java.util.Collections;

public class Deck {
    private int numDecks;
    private ArrayList<Card> cards = new ArrayList<>();

    public Deck(int numDecks) {
        this.numDecks = numDecks;
        reshuffle();
    }

    private void reshuffle() {
        cards.clear();

        for (int i = 0; i < numDecks * 52; i++) {
            cards.add(new Card(i % 13 + 1, i / 13 % 4 + 1));
        }

        Collections.shuffle(cards);
    }

    public Card draw() {
        if (cards.isEmpty()) {
            reshuffle();
        }

        return cards.remove(0);
    }
}
