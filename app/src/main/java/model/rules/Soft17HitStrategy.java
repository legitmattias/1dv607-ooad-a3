package model.rules;

import model.Card;
import model.Player;

public class Soft17HitStrategy implements HitStrategy {
  private static final int hitLimit = 17;

  @Override
  public boolean doHit(Player dealer) {
    int totalScore = dealer.calcScore();

    // Check if total score is 17 and contains a soft 17
    if ((totalScore == 17) && isSoft17(dealer)) {
      return true; // Dealer should hit on soft 17
    }

    return dealer.calcScore() < hitLimit;
  }

  /**
     * Determines if the dealer’s hand is a soft 17 (i.e., total score of 17 with one Ace counted as 11).
     *
     * @param dealer The dealer (Player) whose hand we're inspecting.
     * @return True if the hand is a soft 17, false otherwise.
     */
    private boolean isSoft17(Player dealer) {
      int[] cardScores = { 2, 3, 4, 5, 6, 7, 8, 9, 10, 10, 10, 10, 11 };  // Same mapping as in Player.calcScore()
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
}
