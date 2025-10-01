package fr.ipi.ia.facts;

import fr.ipi.ia.Question;

public final class IntegerFact extends AbstractFact<Integer> {

    public IntegerFact(final String name, final Integer value, final int level, final Question question) {
        super(name, value, level, question);
    }

}
