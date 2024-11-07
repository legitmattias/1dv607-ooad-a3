package model.rules;

import model.Player;

/**
 * The FavorPlayerEndGameStrategy class implements the EndGameStrategy
 * interface.
 * It defines a strategy for determining whether the dealer wins based
 * on the dealer's and player's scores.
 */
public class FavorPlayerEndGameStrategy implements EndGameStrategy {

  /**
   * Checks if the player (dealer) wins the game.
   *
   * @param dealer   the dealer to check.
   * @param player   the player to check.
   * @param maxScore the max limit.
   */
  public boolean isDealerWinner(Player dealer, Player player, int maxScore) {
    if (dealer.calcScore() > maxScore) {
      return false;
    } else if (player.calcScore() > maxScore) {
      return true;
    }
    return dealer.calcScore() > player.calcScore();
  }

  public void accept(RuleVisitor visitor) {
    visitor.visit(this);
  }
}
