package fr.ipi.ia.facts;

import java.time.format.DateTimeParseException;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import fr.ipi.ia.InferenceEngine;
import fr.ipi.ia.Question;
import fr.ipi.ia.UserInterface;

/**
 * La classe {@code FactsFactory} fournit des méthodes pour créer des objets
 * {@link Fact} à partir
 * de différentes sources, notamment à partir de chaînes de caractères formatées
 * ou en interrogeant un moteur d'inférence.
 * 
 * Elle permet de créer des faits de types variés (entiers, flottants, booléens,
 * chaînes de caractères, dates) selon les besoins
 * du système expert. La méthode de création prend en compte le type de fait et
 * son format pour générer l'objet correspondant.
 * 
 * <p>
 * Cette classe utilise des expressions régulières pour analyser et convertir
 * les chaînes de caractères en objets de type {@link Fact}.
 * Elle repose également sur un moteur d'inférence ({@link InferenceEngine})
 * pour générer des faits dynamiquement en fonction des questions
 * posées à l'utilisateur.
 * </p>
 * 
 */
public final class FactsFactory {
    /**
     * Le motif de l'expression régulière utilisé pour analyser les chaînes de
     * caractères représentant des faits.
     * Il permet d'extraire le nom, la valeur et la question associée au fait.
     */
    private static final Pattern FACT_PATTERN = Pattern.compile("([^(=]+)(?:=([^()]+))?(?:\\(([^)]+)\\))?");

    private FactsFactory() {
    }

    /**
     * Crée un fait de type {@link BooleanFact} en interrogeant le moteur
     * d'inférence.
     * 
     * @param fact
     * @param engine
     * @return
     */
    public static Fact createBooleanFact(UserInterface ui, Fact fact, InferenceEngine engine) {
        boolean value = engine.askBooleanValue(ui, fact.getQuestion());
        return new BooleanFact(fact.getName(), value, fact.getLevel(), fact.getQuestion());
    }

    /**
     * Crée un fait de type {@link IntegerFact} en interrogeant le moteur
     * d'inférence.
     * 
     * @param fact
     * @param engine
     * @return
     */
    public static Fact createIntegerFact(UserInterface ui, Fact fact, InferenceEngine engine) {
        int value = engine.askIntegerValue(ui, fact.getQuestion());
        return new IntegerFact(fact.getName(), value, fact.getLevel(), fact.getQuestion());
    }

    /**
     * Crée un fait à partir d'un objet de type {@link Fact}. Cette méthode utilise
     * l'objet {@link InferenceEngine}
     * pour créer un fait du type spécifique en fonction de la classe de l'objet
     * passé en paramètre.
     * 
     * @param fact
     * @param engine
     * @return
     */
    public static Fact create(UserInterface ui, Fact fact, InferenceEngine engine) {
        Fact newFact = null;
        try {
            Class classe = fact.getClass();
            if (classe.equals(BooleanFact.class)) {
                newFact = createBooleanFact(ui, fact, engine);
            } else if (classe.equals(IntegerFact.class)) {
                newFact = createIntegerFact(ui, fact, engine);
            }
        } catch (Exception e) {
            newFact = null;
        }
        return newFact;
    }

    /**
     * Crée un fait à partir d'une chaîne de caractères représentant un fait sous
     * forme textuelle.
     * La chaîne doit être dans le format suivant : "Nom=Valeur (Question)".
     * 
     * @param factAsStringFormat La chaîne de caractères représentant le fait à
     *                           créer.
     * @return Un objet {@link Fact} correspondant à la chaîne de caractères, ou
     *         {@code null} si le format est invalide.
     */
    public static Fact createFact(String factAsStringFormat) {
        factAsStringFormat = factAsStringFormat.trim();

        if (factAsStringFormat.isEmpty()) {
            return null; // Éviter les erreurs sur des entrées vides
        }

        Matcher matcher = FACT_PATTERN.matcher(factAsStringFormat);

        if (matcher.find()) {
            String name = matcher.group(1).trim().replaceAll("[\\(\\)\\[\\]]", "");
            String valueStr = matcher.group(2);
            String questionAsString = matcher.group(3);
            Question question = null;
            if (Objects.nonNull(questionAsString)) {
                question = Question.of(questionAsString);
            }

            if (valueStr != null) {
                valueStr = valueStr.trim();

                try {
                    if (valueStr.matches("-?\\d+")) {
                        return new IntegerFact(name, Integer.parseInt(valueStr), 0, question);
                    } else if (valueStr.equalsIgnoreCase("true") || valueStr.equalsIgnoreCase("false")) {
                        return new BooleanFact(name, Boolean.parseBoolean(valueStr), 0, question);
                    }
                } catch (NumberFormatException | DateTimeParseException e) {
                    return null; // Erreur dans le format des données
                }
            }

            return new BooleanFact(name, true, 0, question); // Cas où il n'y a pas de valeur explicitement définie
        }

        return null; // Format invalide
    }


    /**
     * Crée un fait à partir d'un objet de type {@link Fact}. Cette méthode utilise l'objet {@link InferenceEngine}
     * pour créer un fait du type spécifique en fonction de la classe de l'objet passé en paramètre.
     * 
     * @param userInterface L'interface utilisateur utilisée pour interagir avec l'utilisateur.
     * @param fact L'objet {@link Fact} à utiliser pour créer un nouveau fait.
     * @param inferenceEngine Le moteur d'inférence utilisé pour générer dynamiquement les valeurs.
     * @return Un nouvel objet {@link Fact} du type approprié, ou {@code null} si le type de fait n'est pas reconnu.
     */
    public static final Fact createFact(UserInterface userInterface, Fact fact, InferenceEngine inferenceEngine) {
        Fact newFact = null;
        try {
            Class<?> classe = fact.getClass();
            if (classe.equals(Class.forName(IntegerFact.class.getName()))) {
                newFact = createIntegerFact(userInterface, fact, inferenceEngine);
            }
            else if (classe.equals(Class.forName(BooleanFact.class.getName()))) {
                newFact = createBooleanFact(userInterface, fact, inferenceEngine);
            }
            else {
                newFact = null;
            }
        } catch (ClassNotFoundException ex) {
            newFact = null;
        }
        return newFact;
    }


}
