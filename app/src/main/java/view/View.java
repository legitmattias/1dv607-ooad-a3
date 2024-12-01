package view;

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
   *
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

  void pause(PauseType pauseType);

  /**
   * Retrieves the player's action based on input from the user.
   *
   * @return the {@link ActionEnum} corresponding to the user's input.
   * @throws IllegalArgumentException if the input is not one of the expected characters ('p', 'h', 's', 'q').
   */
  ActionEnum getPlayerAction() throws IllegalArgumentException;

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