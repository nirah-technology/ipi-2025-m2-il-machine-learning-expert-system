package fr.ipi.ia;

import java.util.List;
import java.util.StringJoiner;

public final class Rule {
    private final String name;
    private final List<Fact> premises;
    private final Fact conclusion;
    private final int level;

    public Rule(final String name, final List<Fact> premises, final Fact conclusion, final int level) {
        this.premises = premises;
        this.conclusion = conclusion;
        this.level = level;
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public List<Fact> getPremises() {
        return this.premises;
    }

    public Fact getConclusion() {
        return this.conclusion;
    }

    public int getLevel() {
        return this.level;
    }

    @Override
    public String toString() {
        String result = this.name + " : IF (";
        StringJoiner joiner = new StringJoiner(" AND ");
        for (final Fact fact : this.premises) {
            joiner.add(fact.toString());
        }
        result += joiner.toString();
        result += ") THEN " + this.conclusion.toString();
        return result;
    }

}
