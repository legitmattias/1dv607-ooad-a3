package model.rules;

import model.DealsCards;
import model.Player;

/**
 * The InternationalNewGameStrategy class implements the NewGameStrategy
 * interface.
 * It defines the rules for starting a new game of Blackjack according to
 * International rules.
 */
class InternationalNewGameStrategy implements NewGameStrategy {

  public boolean newGame(DealsCards dealer, Player player) {
    dealer.dealToPlayer(true, player);
    dealer.dealToDealer(true);
    dealer.dealToPlayer(true, player);

    return true;
  }

  public void accept(RuleVisitor visitor) {
    visitor.visit(this);
  }
}