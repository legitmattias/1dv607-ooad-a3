package view;

/**
 * AbstractView provides common functionality for different views in the game.
 * It implements the View interface and provides a method to pause execution.
 */
public abstract class AbstractView implements View {

  /**
   * Pauses the execution for the specified period.
   *
   * @param pauseType The type of pause - decides duration.
   */
  public void pause(PauseType pauseType) {
    try {
      Thread.sleep(pauseType.getDuration());
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }

  /**
   * Clears the console screen.
   */
  protected void clearScreen() {
    for (int i = 0; i < 50; i++) {
      System.out.print("\n");
    }
  }

  /**
   * Reads a single character input from the user.
   *
   * @return The pressed character as an integer.
   */
  public int getInput() {
    try {
      int c = System.in.read();
      while (c == '\r' || c == '\n') {
        c = System.in.read();
      }
      return c;
    } catch (java.io.IOException e) {
      System.out.println("" + e);
      return 0;
    }
  }

  /**
   * Prompts the player for an action and returns the action chosen by the player.
   * This method waits for the player to input their desired action and then
   * returns
   * the corresponding action.
   *
   * @return The action chosen by the player.
   */
  public ActionEnum getPlayerAction() throws IllegalArgumentException {
    int input = getInput();
    switch (input) {
      case 'p':
        return ActionEnum.PLAY;
      case 'h':
        return ActionEnum.HIT;
      case 's':
        return ActionEnum.STAND;
      case 'q':
        return ActionEnum.QUIT;
      default:
        throw new IllegalArgumentException("Invalid player action selected.");
    }
  }

  public abstract void displayActiveRules(String ruleNames);

  public abstract void displayWelcomeMessage();

  public abstract void displayInputPrompt(boolean isGameOver, boolean canHit);

  public abstract void displayCard(model.Card card);

  public abstract void displayPlayerHand(Iterable<model.Card> hand, int score);

  public abstract void displayDealerHand(Iterable<model.Card> hand, int score);

  protected abstract void displayHand(String name, Iterable<model.Card> hand, int score);

  public abstract void displayGameOver(boolean dealerIsWinner);
}
