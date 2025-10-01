package fr.ipi.ia.facts;

import fr.ipi.ia.Question;

public abstract class AbstractFact<T> implements Fact {
    protected String name;
    protected T value;
    protected int level;
    protected Question question;

    /**
     * @param name
     * @param value
     * @param level
     * @param question
     */
    public AbstractFact(final String name, final T value, final int level, final Question question) {
        this.name = name;
        this.value = value;
        this.level = level;
        this.question = question;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public T getValue() {
        return this.value;
    }

    @Override
    public int getLevel() {
        return this.level;
    }

    @Override
    public void setLevel(final int level) {
        this.level = level;
    }

    @Override
    public Question getQuestion() {
        return this.question;
    }

    @Override
    public String toString() {
        return this.name + "=" + this.value + " (" + this.level + ")";
    }
}
