package view;

import controller.GameActionListener;

/**
 * Implements an english console view.
 */
public class EnglishView implements View {
  private GameActionListener actionListener;

  public void setGameActionListener(GameActionListener actionListener) {
    this.actionListener = actionListener;
  }

  /**
   * Pauses the execution for a short period of time.
   * This method causes the current thread to sleep for 2000 milliseconds (2
   * seconds).
   * If the thread is interrupted while sleeping, it will reset the interrupt
   * status.
   */
  public void pause() {
    try {
      Thread.sleep(2000);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }

  /**
   * Shows a welcome message.
   */
  public void displayWelcomeMessage() {
    for (int i = 0; i < 50; i++) {
      System.out.print("\n");
    }
    System.out.println("Hello Black Jack World");
    System.out.println("Type 'p' to Play, 'h' to Hit, 's' to Stand or 'q' to Quit\n");
  }

  /**
   * Returns pressed characters from the keyboard.
   * 
   * @return the pressed character.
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

  @Override
  public boolean getInputAndNotify() {
    System.out.println("Type 'p' to Play, 'h' to Hit, 's' to Stand or 'q' to Quit\n");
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

  public void displayCard(model.Card card) {
    System.out.println("" + card.getValue() + " of " + card.getColor());
  }

  public void displayPlayerHand(Iterable<model.Card> hand, int score) {
    displayHand("Player", hand, score);
  }

  public void displayDealerHand(Iterable<model.Card> hand, int score) {
    for (int i = 0; i < 50; i++) {
      System.out.print("\n");
    }
    displayHand("Dealer", hand, score);
  }

  private void displayHand(String name, Iterable<model.Card> hand, int score) {
    System.out.println(name + " Has: ");
    for (model.Card c : hand) {
      displayCard(c);
    }
    System.out.println("Score: " + score);
    System.out.println("");
  }

  /**
   * Displays the winner of the game.
   * 
   * @param dealerIsWinner True if the dealer is the winner.
   */
  public void displayGameOver(boolean dealerIsWinner) {
    System.out.println("GameOver: ");
    if (dealerIsWinner) {
      System.out.println("Dealer Won!");
    } else {
      System.out.println("You Won!");
    }

  }
}
