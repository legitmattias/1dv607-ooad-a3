package model.rules;

/**
 * The AmericanRulesFactory class implements the RulesFactory interface.
 * This factory provides the specific combination of rules commonly used in
 * American-style Blackjack.
 * <p>
 * Rule Details:
 * - NewGameStrategy: American style, dealing two cards to the player and two
 * cards to the dealer
 * (one face-up, one face-down).
 * - HitStrategy: Soft 17 rule, where the dealer hits on a "soft" 17 (Ace
 * counted as 11).
 * - EndGameStrategy: Basic, where the dealer wins ties if scores are equal.
 * </p>
 */
public class AmericanRulesFactory implements RulesFactory {

  @Override
  public NewGameStrategy createNewGameStrategy() {
    return new AmericanNewGameStrategy();
  }

  @Override
  public HitStrategy createHitStrategy() {
    return new Soft17HitStrategy();
  }

  @Override
  public EndGameStrategy createEndGameStrategy() {
    return new BasicEndGameStrategy();
  }
}
