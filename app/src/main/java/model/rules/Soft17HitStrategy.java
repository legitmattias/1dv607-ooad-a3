package model.rules;

import model.Card;
import model.Player;

/**
 * The Soft17HitStrategy class implements the HitStrategy interface. It defines
 * a strategy for determining whether a dealer should hit based on the dealer's
 * current score. In this strategy, the dealer will hit if their score is below
 * a
 * specified limit, unless the hand is a soft 17.
 */
public class Soft17HitStrategy implements HitStrategy {
  private static final int hitLimit = 17;

  @Override
  public boolean doHit(Player dealer) {
    int totalScore = dealer.calcScore();

    if ((totalScore == 17) && isSoft17(dealer)) {
      return true;
    }

    return dealer.calcScore() < hitLimit;
  }

  /**
   * Determines if the dealer’s hand is a soft 17 (i.e., total score of 17 with
   * one Ace counted as 11).
   *
   * @param dealer The dealer (Player) whose hand we're inspecting.
   * @return True if the hand is a soft 17, false otherwise.
   */
  private boolean isSoft17(Player dealer) {
    int[] cardScores = { 2, 3, 4, 5, 6, 7, 8, 9, 10, 10, 10, 10, 11 };
    int scoreWithoutAces = 0;
    int aceCount = 0;

    // Calculate the score without Aces and count Aces
    for (Card card : dealer.getHand()) {
      if (card.getValue() == Card.Value.Ace) {
        aceCount++;
      } else if (card.getValue() != Card.Value.Hidden) {
        scoreWithoutAces += cardScores[card.getValue().ordinal()];
      }
    }

    // Check if the hand can be a soft 17: one Ace counted as 11, others as 1
    return aceCount > 0 && (scoreWithoutAces + 11 + (aceCount - 1)) == 17;
  }

  public void accept(RuleVisitor visitor) {
    visitor.visit(this);
  }
}
