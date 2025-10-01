package fr.ipi.ia;

import java.util.List;

public interface UserInterface {
    int askIntegerValue(String question);
    boolean askBooleanValue(String question);

    void displayFacts(List<Fact> facts);
    void displayRules(List<Rule> rules);

}
