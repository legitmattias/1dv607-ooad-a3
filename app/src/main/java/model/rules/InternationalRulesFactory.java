package model.rules;

/**
 * The InternationalRulesFactory class implements the RulesFactory interface.
 * This factory provides the specific combination of rules commonly used in
 * International-style Blackjack.
 * <p>
 * Rule Details:
 * - NewGameStrategy: International style, dealing two cards to the player and
 * two cards to the dealer, both face-up.
 * - HitStrategy: Basic strategy, where the dealer stands on all 17s (no Soft 17
 * rule).
 * - EndGameStrategy: FavorDealer, where the dealer is favored in case of a tie.
 * </p>
 */
public class InternationalRulesFactory implements RulesFactory {

  @Override
  public NewGameStrategy createNewGameStrategy() {
    return new InternationalNewGameStrategy();
  }

  @Override
  public HitStrategy createHitStrategy() {
    return new BasicHitStrategy();
  }

  @Override
  public EndGameStrategy createEndGameStrategy() {
    return new BasicEndGameStrategy();
  }
}
