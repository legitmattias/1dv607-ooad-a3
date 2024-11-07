package model.rules;

/**
 * The RuleVisitor interface defines methods for visiting different game
 * strategies.
 */
public interface RuleVisitor {
  void visit(HitStrategy hitStrategy);

  void visit(NewGameStrategy newGameStrategy);

  void visit(EndGameStrategy endGameStrategy);
}
