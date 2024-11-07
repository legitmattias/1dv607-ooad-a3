package model.rules;

/**
 * The RulesFactory interface defines methods for creating various game
 * rules constellations.
 */
public interface RulesFactory {
  NewGameStrategy createNewGameStrategy();

  HitStrategy createHitStrategy();

  EndGameStrategy createEndGameStrategy();
}
