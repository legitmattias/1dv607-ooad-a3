package model.rules;

import model.Player;

public class BasicEndGameStrategy implements EndGameStrategy {
  public boolean isDealerWinner(Player dealer, Player player, int maxScore) {
    if (player.calcScore() > maxScore) {
      return true;
    } else if (dealer.calcScore() > maxScore) {
      return false;
    }
    return dealer.calcScore() >= player.calcScore();
  }
}
