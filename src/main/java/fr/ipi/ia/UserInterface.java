package fr.ipi.ia;

import java.util.List;

import fr.ipi.ia.facts.Fact;
import fr.ipi.ia.rules.Rule;

/**
 * Interface représentant l'interface utilisateur pour un système expert.
 * Cette interface définit les méthodes nécessaires pour interagir avec l'utilisateur
 * dans le cadre d'un système expert. Elle étend l'interface {@link Interrogator}
 * pour inclure les méthodes de collecte des réponses de l'utilisateur,
 * et ajoute des méthodes spécifiques pour afficher les faits et les règles.
 *
 * 
 * @author Nicolas METIVIER
 * @version 1.0
 */
public interface UserInterface {

    /**
     * Affiche une liste de faits à l'utilisateur.
     * 
     * @param fact La liste des faits à afficher.
     */
    void displayFacts(List<Fact> fact);

    /**
     * Affiche une liste de règles à l'utilisateur.
     * 
     * @param rules La liste des règles à afficher.
     */
    void displayRules(List<Rule> rules);


    /**
     * Pose une question à l'utilisateur pour obtenir une valeur entière.
     * 
     * @param question La question à poser à l'utilisateur.
     * @return La valeur entière fournie par l'utilisateur.
     */
    int askIntegerValue(Question question);

    /**
     * Pose une question à l'utilisateur pour obtenir une valeur booléenne.
     * 
     * @param question La question à poser à l'utilisateur.
     * @return La valeur booléenne fournie par l'utilisateur.
     */
    boolean askBooleanValue(Question question);

}
