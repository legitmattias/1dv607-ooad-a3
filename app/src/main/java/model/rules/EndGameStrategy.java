package model.rules;

import model.Player;

public interface EndGameStrategy {
  public boolean isDealerWinner(Player dealer, Player player, int maxScore);
}
