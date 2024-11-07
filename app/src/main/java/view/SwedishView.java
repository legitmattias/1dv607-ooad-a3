package view;

import controller.GameActionListener;

/**
 * Implements a Swedish console view.
 */
public class SwedishView implements View {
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
   * @param pauseType pauseType The type of pause - decides duration.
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
  private void clearScreen() {
    for (int i = 0; i < 50; i++) {
      System.out.print("\n");
    }
  }

  @Override
  public void displayActiveRules(String ruleNames) {
    System.out.println("Aktiva Regler: " + ruleNames);
  }

  /**
   * Displays the initial welcome message in Swedish. Should be called only once
   * at the start of the game.
   */
  public void displayWelcomeMessage() {
    clearScreen();
    System.out.println("Hej Black Jack-världen");
    System.out.println("----------------------");
  }

  /**
   * Displays an input prompt based on the game state and player’s ability to hit.
   *
   * @param isGameOver true if the game is over and a new game can be started,
   *                   false otherwise.
   * @param canHit     true if the player can take additional cards (score is
   *                   below 21), false if the player cannot hit.
   */
  @Override
  public void displayInputPrompt(boolean isGameOver, boolean canHit) {
    if (isGameOver) {
      System.out
          .println("\nSkriv 'p' för att Spela, 'h' för att Ta Kort, 's' för att Stanna eller 'q' för att Avsluta\n");
    } else if (canHit) {
      System.out.println("\nSkriv 'h' för att Ta Kort, 's' för att Stanna eller 'q' för att Avsluta\n");
    } else {
      System.out.println("\nSkriv 's' för att Stanna eller 'q' för att Avsluta\n");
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

  /**
   * Displays a single card's value and color in Swedish.
   *
   * @param card The card to display.
   */
  public void displayCard(model.Card card) {
    if (card.getColor() == model.Card.Color.Hidden) {
      System.out.println("Dolt Kort");
    } else {
      String[] colors = { "Hjärter", "Spader", "Ruter", "Klöver" };
      String[] values = { "två", "tre", "fyra", "fem", "sex", "sju", "åtta", "nio", "tio",
          "knekt", "dam", "kung", "ess" };
      System.out.println("" + colors[card.getColor().ordinal()] + " " + values[card.getValue().ordinal()]);
    }
  }

  /**
   * Displays the player's hand and score in Swedish.
   *
   * @param hand  The player's hand of cards.
   * @param score The player's current score.
   */
  public void displayPlayerHand(Iterable<model.Card> hand, int score) {
    displayHand("Spelare", hand, score);
  }

  /**
   * Clears the screen, then displays the dealer's hand and score in Swedish.
   *
   * @param hand  The dealer's hand of cards.
   * @param score The dealer's current score.
   */
  public void displayDealerHand(Iterable<model.Card> hand, int score) {
    clearScreen(); // Clear screen before each "frame".
    displayHand("Croupier", hand, score);
  }

  /**
   * Displays a hand of cards for a specified player and their score in Swedish.
   *
   * @param name  The name of the player (e.g., "Spelare" or "Croupier").
   * @param hand  The player's hand of cards.
   * @param score The player's current score.
   */
  private void displayHand(String name, Iterable<model.Card> hand, int score) {
    System.out.println(name + " Har: ");
    for (model.Card c : hand) {
      displayCard(c);
    }
    System.out.println("Poäng: " + score);
    System.out.println("");
  }

  /**
   * Displays the game over message and the winner in Swedish.
   *
   * @param dealerIsWinner True if the dealer won, false if the player won.
   */
  public void displayGameOver(boolean dealerIsWinner) {
    System.out.println("Slut:");
    if (dealerIsWinner) {
      System.out.println("Croupiern Vann!");
    } else {
      System.out.println("Du vann!");
    }
  }
}
