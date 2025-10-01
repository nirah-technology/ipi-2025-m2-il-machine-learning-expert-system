package fr.ipi.ia;

import java.util.Objects;
import java.util.Optional;

public final class InferenceEngine {
    private final FactsBase knownFacts;
    private final RulesBase rules;
    private final UserInterface ui;
    private int maxRuleLevel = -1;

    public InferenceEngine(final FactsBase knownFacts, final RulesBase rules, final UserInterface ui) {
        this.knownFacts = knownFacts;
        this.rules = rules;
        this.ui = ui;
    }

    public InferenceEngine(final UserInterface ui) {
        this(new FactsBase(), new RulesBase(), ui);
    }

    public int askIntegerValue(final String question) {
        return this.ui.askIntegerValue(question);
    }

    public boolean askBooleanValue(final String question) {
        return this.ui.askBooleanValue(question);
    }

    public int isApplicable(final Rule rule) {
        int levelMax = -1;
        for (final Fact fact : rule.getPremises()) {
            final Optional<Fact> foundedFactOptional = this.knownFacts.searchFactByName(fact.getName());
            Fact foundedFact = foundedFactOptional.orElse(null);
            if (foundedFactOptional.isEmpty()) {
                if (Objects.nonNull(fact.getQuestion())) {
                    foundedFact = FactFactory.create(fact, this);
                    this.knownFacts.addFact(foundedFact);
                } else {
                    return -1;
                }
            }
            if (!foundedFact.getValue().equals(fact.getValue())) {
                return -1;
            }
            levelMax = Math.max(levelMax, foundedFact.getLevel());
        }

        return levelMax;
    }

    public Rule findRule(final RulesBase rulesBase) {
        for (final Rule rule : rulesBase.getRules()) {
            final int level = this.isApplicable(rule);
            if (level != -1) {
                maxRuleLevel = level;
                return rule;
            }
        }
        return null;
    
    }

    public void resolve() {
        final RulesBase rulesBase = new RulesBase();
        for (final Rule rule : this.rules.getRules()) {
            rulesBase.addRule(rule);
        }
        this.knownFacts.clear();
        Rule rule = this.findRule(rulesBase);
        while (Objects.nonNull(rule)) {
            Fact newFact = rule.getConclusion();
            newFact.setLevel(this.maxRuleLevel + 1);
            this.knownFacts.addFact(newFact);
            rulesBase.deleteRule(rule);
            rule = this.findRule(rulesBase);
        }
    }

}
