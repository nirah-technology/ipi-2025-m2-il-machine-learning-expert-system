package fr.ipi.ia.rules;

import java.util.ArrayList;
import java.util.List;

public class RulesBase {
    private final List<Rule> rules;

    public RulesBase() {
        this.rules = new ArrayList<>();
    }

    public void addRule(final Rule rule) {
        this.rules.add(rule);
    }

    public List<Rule> getRules() {
        return this.rules;
    }

    public void deleteRule(final Rule rule) {
        this.rules.remove(rule);
    }

    public void clear() {
        this.rules.clear();
    }
}
