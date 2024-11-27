package model.rules;

import model.DealsCards;
import model.Player;

/**
 * Rule interface for mangaing the start of a new game. I.e. dealing the cards.
 */
public interface NewGameStrategy {
  /**
   * Encapsulates the start of a new game. I.e. should deal cards to dealer and player according to some rule.

   * @param dealer The dealer to operate on.
   * @return True if the game could be started.
   */
  boolean newGame(DealsCards dealer, Player player);
}