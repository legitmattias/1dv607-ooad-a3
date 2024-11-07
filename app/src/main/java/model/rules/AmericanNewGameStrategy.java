package model.rules;

import model.DealsCards;
import model.Player;

/**
 * The AmericanNewGameStrategy class implements the NewGameStrategy interface.
 * It defines the rules for starting a new game of Blackjack according to
 * American rules.
 * In this strategy, both the player and the dealer are dealt two cards,
 * with one of the dealer's cards being hidden from the player.
 */
class AmericanNewGameStrategy implements NewGameStrategy {

  public boolean newGame(DealsCards dealer, Player player) {
    dealer.dealToPlayer(true, player);
    dealer.dealToDealer(true);
    dealer.dealToPlayer(true, player);
    dealer.dealToDealer(false);

    return true;
  }

  public void accept(RuleVisitor visitor) {
    visitor.visit(this);
  }
}