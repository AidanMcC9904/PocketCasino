package io.github.aidanmccammitt.PocketCasino;

public final class Card {
    private final Suit suit;
    private final Rank rank;

    public Card(Suit suit, Rank rank) {
        this.suit = suit;
        this.rank = rank;
    }
    public Suit getSuit() { return suit; }
    public Rank getRank() { return rank; }
}
