package model.rules;

/**
 * The CustomFavorPlayerRulesFactory class implements the RulesFactory
 * interface.
 * This factory provides a custom rule configuration that favors the player and
 * combines rules from both American and International styles.
 * <p>
 * Rule Details:
 * - NewGameStrategy: American style, dealing two cards to the player and two
 * cards to the dealer
 * (one face-up, one face-down).
 * - HitStrategy: Basic strategy, where the dealer stands on all 17s (no Soft 17
 * rule).
 * - EndGameStrategy: FavorPlayer, where the player is favored in case of a tie.
 * </p>
 */
public class CustomFavorPlayerRulesFactory implements RulesFactory {

  @Override
  public NewGameStrategy createNewGameStrategy() {
    return new AmericanNewGameStrategy();
  }

  @Override
  public HitStrategy createHitStrategy() {
    return new BasicHitStrategy();
  }

  @Override
  public EndGameStrategy createEndGameStrategy() {
    return new FavorPlayerEndGameStrategy();
  }
}
