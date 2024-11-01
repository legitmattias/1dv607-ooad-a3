package controller;

/**
 * The GameActionListener interface defines the methods that must be implemented by any class
 * that listens for game actions.
 * <p>
 * This interface defines methods for starting a new game, executing a "hit" action, and
 * executing a "stand" action.
 * </p>
 */
public interface GameActionListener {
  /**
   * Starts a new game by resetting the game state.
   * <p>
   * This method initializes a new game round by resetting the dealer's and player's hands,
   * then updates the view to reflect the new game state.
   * </p>
   */
  public void onNewGame();

  /**
   * Executes a "hit" action in the game, adding a card to the player's hand.
   * <p>
   * This method draws a card for the player and updates the game view to reflect the new state.
   * If the action results in the game ending, the view will display the game over status.
   * </p>
   */
  public void onHit();

  /**
   * Executes a "stand" action in the game, allowing the dealer to play.
   * <p>
   * This method completes the player's turn, allowing the dealer to draw cards as needed.
   * Once the dealer's turn is complete, the view updates to show the final game outcome.
   * </p>
   */
  public void onStand();
}
