package model.rules;

import model.Card;
import model.Dealer;
import model.Deck;
import model.Player;

/**
 * The AmericanNewGameStrategy class implements the NewGameStrategy interface.
 * It defines the rules for starting a new game of Blackjack according to American rules.
 * In this strategy, both the player and the dealer are dealt two cards,
 * with one of the dealer's cards being hidden from the player.
 */
class AmericanNewGameStrategy implements NewGameStrategy {

  public boolean newGame(Deck deck, Dealer dealer, Player player) {
    Card.Mutable c;

    c = deck.getCard();
    c.show(true);
    player.dealCard(c);

    c = deck.getCard();
    c.show(true);
    dealer.dealCard(c);

    c = deck.getCard();
    c.show(true);
    player.dealCard(c);

    c = deck.getCard();
    c.show(false);
    dealer.dealCard(c);

    return true;
  }
}