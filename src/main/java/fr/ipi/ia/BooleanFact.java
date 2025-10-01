package fr.ipi.ia;

public final class BooleanFact extends AbstractFact<Boolean> {

    public BooleanFact(final String name, final Boolean value, final int level, final String question) {
        super(name, value, level, question);
    }

    @Override
    public String toString() {
        String result = "";
        if (!value) {
            result += "!";
        }
        result += this.name + " (" +this.level + ")";
        return result;
    }

}
