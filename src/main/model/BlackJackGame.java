package model;

public class BlackJackGame {
    private Dealer gameDealer;
    private Shoe dealerShoe;

    public BlackJackGame(int decks) {
        dealerShoe = new Shoe(decks);
        gameDealer = new Dealer();
    }

    // EFFECTS: add a deck to the dealer shoe
    public void addDeck() {
        dealerShoe.addDeck();
    }

    // EFFECTS: remove a deck to the dealer shoe
    public void removeDeck() {
        dealerShoe.removeDeck();
    }

    // getter 
    public Shoe getShoe() {
    return dealerShoe;
    }
}
