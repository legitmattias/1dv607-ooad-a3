package model.rules;

import model.Player;

/**
 * Rule interface that encapsulates when a player (the dealer) should take more
 * cards.
 */
public interface HitStrategy {
  /**
   * Checks if the player (dealer) should take more cards.
   * 
   * @param dealer the player to check.
   * @return True if the rule decided the player should take another card.
   */
  boolean doHit(Player dealer);

  /**
   * Accepts a visitor that can perform operations on this strategy type.
   * This method allows the visitor to access the specific implementation
   * of the strategy and carry out actions based on the type of strategy.
   *
   * @param visitor the visitor instance that will interact with this strategy
   */
  void accept(RuleVisitor visitor);

}