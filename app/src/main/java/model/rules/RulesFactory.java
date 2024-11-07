package model.rules;

public interface RulesFactory {
    NewGameStrategy createNewGameStrategy();
    HitStrategy createHitStrategy();
    EndGameStrategy createEndGameStrategy();
}
