package model.rules;

import model.Player;

/**
 * The BasicHitStrategy class implements the HitStrategy interface.
 * It defines a basic strategy for determining whether a dealer should hit based
 * on the dealer's current score.
 * In this strategy, the dealer will hit if their score is below a specified
 * limit.
 */
class BasicHitStrategy implements HitStrategy {
  private static final int hitLimit = 17;

  public boolean doHit(Player dealer) {
    return dealer.calcScore() < hitLimit;
  }

  public void accept(RuleVisitor visitor) {
    visitor.visit(this);
  }
}