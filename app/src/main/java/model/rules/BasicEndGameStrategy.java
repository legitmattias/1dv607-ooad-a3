package model.rules;

import model.Player;

/**
 * The BasicEndGameStrategy class implements the EndGameStrategy interface.
 * It defines a basic strategy for determining whether the dealer wins based
 * on the dealer's and player's scores.
 */
public class BasicEndGameStrategy implements EndGameStrategy {

  @Override
  public boolean isDealerWinner(Player dealer, Player player, int maxScore) {
    if (player.calcScore() > maxScore) {
      return true;
    } else if (dealer.calcScore() > maxScore) {
      return false;
    }
    return dealer.calcScore() >= player.calcScore();
  }

  public void accept(RuleVisitor visitor) {
    visitor.visit(this);
  }
}
