package fr.ipi.ia;

/**
 * L'interface {@code Interrogator} définit les méthodes permettant d'interroger un utilisateur
 * pour obtenir des valeurs de différents types (entier, booléen, chaîne de caractères, flottant, date/heure).
 * Ces méthodes sont utilisées par le moteur d'inférence pour collecter les informations nécessaires
 * à la prise de décision dans un système expert.
 * 
 * Chaque méthode pose une question spécifique à l'utilisateur et attend une réponse du type approprié.
 * Elle est conçue pour être implémentée par des classes qui interagiront avec l'utilisateur, comme des
 * interfaces graphiques ou en ligne de commande.
 * 
 * Exemple d'utilisation :
 * <pre>
 *   Interrogator interrogator = new MyUserInterface();
 *   int age = interrogator.askIntegerValue("Quel est votre âge ?");
 * </pre>
 * 
 * @author Nicolas METIVIER
 * @version 1.0
 */
public interface Interrogator {

    /**
     * Pose une question à l'utilisateur pour obtenir une valeur entière.
     * 
     * @param userInterface L'interface utilisateur utilisée pour interagir avec l'utilisateur.
     * @param question La question à poser à l'utilisateur.
     * @return La valeur entière fournie par l'utilisateur.
     */
    int askIntegerValue(UserInterface userInterface, Question question);

    /**
     * Pose une question à l'utilisateur pour obtenir une valeur booléenne.
     * 
     * @param userInterface L'interface utilisateur utilisée pour interagir avec l'utilisateur.
     * @param question La question à poser à l'utilisateur.
     * @return La valeur booléenne fournie par l'utilisateur.
     */
    boolean askBooleanValue(UserInterface userInterface, Question question);

}
