package model.rules;

import model.Player;

/**
 * Rule interface that encapsulates when a player (the dealer) wins.
 */
public interface EndGameStrategy {

  /**
   * Checks if the player (dealer) wins the game.
   *
   * @param dealer the dealer to check.
   * @param player the player to check.
   * @param maxScore the max limit.
   * @return True if the dealer wins.
   */
  public boolean isDealerWinner(Player dealer, Player player, int maxScore);
}
