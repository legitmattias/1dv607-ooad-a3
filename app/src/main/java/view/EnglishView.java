package view;

/**
 * Implements an English console view.
 */
public class EnglishView extends AbstractView {

  /**
   * {@inheritDoc}
   */
  @Override
  public void displayActiveRules(String ruleNames) {
    System.out.println("Active Rules: " + ruleNames);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void displayWelcomeMessage() {
    clearScreen();
    System.out.println("Hello Black Jack World");
    System.out.println("----------------------");
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void displayInputPrompt(boolean isGameOver, boolean canHit) {
    if (isGameOver) {
      System.out.println("\nType 'p' to Play, 'h' to Hit, 's' to Stand or 'q' to Quit\n");
    } else if (canHit) {
      System.out.println("\nType 'h' to Hit, 's' to Stand or 'q' to Quit\n");
    } else {
      System.out.println("\nType 's' to Stand or 'q' to Quit\n");
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void displayCard(model.Card card) {
    System.out.println("" + card.getValue() + " of " + card.getColor());
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void displayPlayerHand(Iterable<model.Card> hand, int score) {
    displayHand("Player", hand, score);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void displayDealerHand(Iterable<model.Card> hand, int score) {
    clearScreen(); // Clear screen before each "frame".
    displayHand("Dealer", hand, score);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected void displayHand(String name, Iterable<model.Card> hand, int score) {
    System.out.println(name + " Has: ");
    for (model.Card c : hand) {
      displayCard(c);
    }
    System.out.println("Score: " + score);
    System.out.println("");
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void displayGameOver(boolean dealerIsWinner) {
    System.out.println("Game Over:");
    if (dealerIsWinner) {
      System.out.println("Dealer Won!");
    } else {
      System.out.println("You Won!");
    }
  }
}
