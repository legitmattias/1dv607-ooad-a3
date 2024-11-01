package model.rules;

import model.Player;

public class FavorPlayerEndGameStrategy implements EndGameStrategy{
  public boolean isDealerWinner(Player dealer, Player player, int maxScore) {
    if (dealer.calcScore() > maxScore) {
      return false;
    } else if (player.calcScore() > maxScore) {
      return true;
    }
    return dealer.calcScore() > player.calcScore();
  }
}
