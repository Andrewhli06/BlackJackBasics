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
        // stub
    }

    // EFFECTS: remove a deck to the dealer shoe
    public void removeDeck() {
        //stub
    }

    // getter 
    public Shoe getShoe() {
        return null;
    }
}
