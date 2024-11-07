package view;

/**
 * Implements a Swedish console view.
 */
public class SwedishView extends AbstractView {

  /**
   * {@inheritDoc}
   */
  @Override
  public void displayActiveRules(String ruleNames) {
    System.out.println("Aktiva Regler: " + ruleNames);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void displayWelcomeMessage() {
    clearScreen();
    System.out.println("Hej Black Jack-världen");
    System.out.println("----------------------");
  }

  /**
   * {@inheritDoc}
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
   * {@inheritDoc}
   */
  @Override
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
   * {@inheritDoc}
   */
  @Override
  public void displayPlayerHand(Iterable<model.Card> hand, int score) {
    displayHand("Spelare", hand, score);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void displayDealerHand(Iterable<model.Card> hand, int score) {
    clearScreen(); // Clear screen before each "frame".
    displayHand("Croupier", hand, score);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  protected void displayHand(String name, Iterable<model.Card> hand, int score) {
    System.out.println(name + " Har: ");
    for (model.Card c : hand) {
      displayCard(c);
    }
    System.out.println("Poäng: " + score);
    System.out.println("");
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void displayGameOver(boolean dealerIsWinner) {
    System.out.println("Slut:");
    if (dealerIsWinner) {
      System.out.println("Croupiern Vann!");
    } else {
      System.out.println("Du vann!");
    }
  }
}
