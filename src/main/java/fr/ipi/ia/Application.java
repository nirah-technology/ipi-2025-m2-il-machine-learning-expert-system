package fr.ipi.ia;

import java.io.Console;
import java.util.List;

public class Application implements UserInterface {

    @Override
    public int askIntegerValue(String question) {
        final Console console = System.console();
        console.printf(question);
        String userValueAsString = console.readLine();
        int userValue;
        try {
            userValue = Integer.parseInt(userValueAsString);
        } catch (NumberFormatException e) {
            userValue = 0;
        }
        return userValue;
    }

    @Override
    public boolean askBooleanValue(String question) {
        final Console console = System.console();
        console.printf(question);
        String[] allowedValues = {
            "oui",
            "non"
        };
        String userValue = console.readLine();
        boolean result = false;
        for (String allowedValue : allowedValues) {
            if (userValue.equalsIgnoreCase(allowedValue)) {
                result = true;
                break;
            }
        }
        return result;
    }

    @Override
    public void displayFacts(List<Fact> facts) {
        final Console console = System.console();
        for (Fact fact : facts) {
            console.printf(fact.toString() + "\n");
        }
    }

    @Override
    public void displayRules(List<Rule> rules) {
        final Console console = System.console();
        for (Rule rule : rules) {
            console.printf(rule.toString() + "\n");
        }
    }
    
}
