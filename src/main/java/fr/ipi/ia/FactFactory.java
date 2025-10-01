package fr.ipi.ia;

public final class FactFactory {
    private FactFactory() { }


    public static Fact createBooleanFact(Fact fact, InferenceEngine engine) {
        boolean value = engine.askBooleanValue(fact.getQuestion());
        return new BooleanFact(fact.getName(), value, fact.getLevel(), fact.getQuestion());
    }
    
    public static Fact createIntegerFact(Fact fact, InferenceEngine engine) {
        int value = engine.askIntegerValue(fact.getQuestion());
        return new IntegerFact(fact.getName(), value, fact.getLevel(), fact.getQuestion());
    }

    public static Fact create(Fact fact, InferenceEngine engine) {
        Fact newFact = null;
        try {
            Class classe = fact.getClass();
            if (classe.equals(BooleanFact.class)) {
                newFact = createBooleanFact(fact, engine);
            } else if (classe.equals(IntegerFact.class)) {
                newFact = createIntegerFact(fact, engine);
            }
        } catch (Exception e) {
            newFact = null;
        }
        return fact;
    }

}
