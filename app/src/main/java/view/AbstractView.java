package view;

import controller.GameActionListener;

public abstract class AbstractView implements View {
  private GameActionListener actionListener;

  /**
   * Registers a GameActionListener to handle user input actions.
   *
   * @param actionListener The GameActionListener to register.
   */
  public void setGameActionListener(GameActionListener actionListener) {
    this.actionListener = actionListener;
  }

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
   * Displays the input prompt and notifies the GameActionListener based on user
   * input.
   *
   * @return true if the game should continue, false if it should quit.
   */
  @Override
  public boolean getInputAndNotify() {
    int input = getInput();
    switch (input) {
      case 'p':
        actionListener.onNewGame();
        break;
      case 'h':
        actionListener.onHit();
        break;
      case 's':
        actionListener.onStand();
        break;
      case 'q':
        return false;
      default:
        break;
    }
    return true;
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
