package model.rules;

import java.util.ArrayList;
import java.util.List;

/**
 * RuleDisplayVisitor is used to gather descriptions of all active rules.
 * This visitor collects the names of strategies currently in use and formats them for display.
 */
public class RuleDisplayVisitor implements RuleVisitor {

    private List<String> ruleNames;

    /**
     * Initializes the visitor with an empty list to store rule names.
     */
    public RuleDisplayVisitor() {
        ruleNames = new ArrayList<>();
    }

    /**
     * Visits a NewGameStrategy rule and adds its name to the list.
     * @param rule the NewGameStrategy rule being visited.
     */
    public void visit(NewGameStrategy rule) {
        ruleNames.add("New Game Rule: " + rule.getClass().getSimpleName());
    }

    /**
     * Visits a HitStrategy rule and adds its name to the list.
     * @param rule the HitStrategy rule being visited.
     */
    public void visit(HitStrategy rule) {
        ruleNames.add("Hit Rule: " + rule.getClass().getSimpleName());
    }

    /**
     * Visits an EndGameStrategy rule and adds its name to the list.
     * @param rule the EndGameStrategy rule being visited.
     */
    public void visit(EndGameStrategy rule) {
        ruleNames.add("End Game Rule: " + rule.getClass().getSimpleName());
    }

    /**
     * Returns a formatted string of all rule names collected by the visitor.
     * @return a single string containing all rule names.
     */
    public String getRuleNames() {
        return String.join(", ", ruleNames);
    }
}
