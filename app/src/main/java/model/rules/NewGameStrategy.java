package model.rules;

import model.DealsCards;
import model.Player;

/**
 * Rule interface for mangaing the start of a new game. I.e. dealing the cards.
 */
public interface NewGameStrategy {
  /**
   * Encapsulates the start of a new game. I.e. should deal cards to dealer and
   * player according to some rule.
   * 
   * @param dealer The dealer to operate on.
   * @return True if the game could be started.
   */
  boolean newGame(DealsCards dealer, Player player);

  /**
   * Accepts a visitor that can perform operations on this strategy type.
   * This method allows the visitor to access the specific implementation
   * of the strategy and carry out actions based on the type of strategy.
   *
   * @param visitor the visitor instance that will interact with this strategy
   */
  void accept(RuleVisitor visitor);

}