package fr.ipi.ia;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import fr.ipi.ia.rules.Rule;

public class Main {
    public static void main(String[] args) throws IOException {
        UserInterface ui = new Application();
        ExpertSystem expertSystem = ExpertSystem.newInstance();

        Files.readAllLines(new File("src/main/resources/geometry.rulex").toPath()).forEach(line -> {
            expertSystem.addRule(Rule.parseRuleAsHumanFormat(line));
        });
        expertSystem.resolve(ui);

    }
}