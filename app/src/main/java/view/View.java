package view;

import controller.GameActionListener;

/**
 * Encapsulates the generic view functionality.
 */
public interface View {

  /**
   * Shows a welcome message.
   */
  void displayWelcomeMessage();

  /**
     * Displays the active rules at the start of a new game.
     * @param ruleNames a string representing the names of active rules.
     */
    void displayActiveRules(String ruleNames);

  /**
   * Returns pressed characters from the keyboard.
   *
   * @return the pressed character.
   */
  int getInput();

  /**
   * Displays an input prompt based on the current game state and player’s ability
   * to hit.
   *
   * @param isGameOver true if the game is over and a new game can be started,
   *                   false otherwise.
   * @param canHit     true if the player can take additional cards (score is
   *                   below 21), false if the player cannot hit.
   */
  void displayInputPrompt(boolean isGameOver, boolean canHit);

  /**
   * Sets the game action listener to handle game events such as new game, hit,
   * and stand actions.
   * <p>
   * This method registers a {@code GameActionListener} that will respond to game
   * actions.
   * The listener's methods are called whenever corresponding game events occur,
   * allowing
   * external classes to handle these events and update the game state or view
   * accordingly.
   * </p>
   *
   * @param gameActionListener the {@code GameActionListener} to register for
   *                           handling game events
   */
  void setGameActionListener(GameActionListener gameActionListener);

  void pause(PauseType pauseType);

  /**
   * Processes player input and notifies the game action listener of the selected
   * action.
   * <p>
   * This method captures player input and executes the corresponding game action
   * by
   * invoking methods on the registered {@code GameActionListener}:
   * <ul>
   * <li>{@code 'p'} starts a new game by calling {@code onNewGame}.</li>
   * <li>{@code 'h'} adds a card to the player's hand by calling
   * {@code onHit}.</li>
   * <li>{@code 's'} completes the player's turn by calling {@code onStand}.</li>
   * <li>{@code 'q'} quits the game, and the method returns {@code false} to
   * indicate the end of the game.</li>
   * </ul>
   * </p>
   *
   * @return {@code true} if the game should continue; {@code false} if the game
   *         should end.
   */
  boolean getInputAndNotify();

  /**
   * Displays a card.
   *
   * @param card The card to display.
   */
  void displayCard(model.Card card);

  /**
   * Displays the cards and score of the player.
   *
   * @param hand  the player's hand.
   * @param score the player's score.
   */
  void displayPlayerHand(Iterable<model.Card> hand, int score);

  /**
   * Displays the cards and score of the dealer.
   *
   * @param hand  the dealer's score.
   * @param score the players's score.
   */
  void displayDealerHand(Iterable<model.Card> hand, int score);

  /**
   * Displays the winner of the game.
   *
   * @param dealerIsWinner True if the dealer is the winner.
   */
  void displayGameOver(boolean dealerIsWinner);
}