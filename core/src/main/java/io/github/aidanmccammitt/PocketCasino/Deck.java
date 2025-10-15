package io.github.aidanmccammitt.PocketCasino;

import java.util.ArrayList;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.List;

public class Deck {
    private final ArrayDeque<Card> cards = new ArrayDeque<>(52);

    public Deck() {
        List<Card> tmp = new ArrayList<>(52);
        for (Suit s : Suit.values())
            for (Rank r : Rank.values())
                tmp.add(new Card(s, r));
        Collections.shuffle(tmp);
        for (Card c : tmp) cards.push(c); // top of the deck
    }

    public Card draw() { return cards.pop(); }
    public int size()  { return cards.size(); }
}
