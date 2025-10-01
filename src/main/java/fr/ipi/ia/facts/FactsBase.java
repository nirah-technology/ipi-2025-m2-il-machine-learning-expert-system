package fr.ipi.ia.facts;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public final class FactsBase {
    private final List<Fact> facts;

    public FactsBase() {
        this.facts = new ArrayList<>();
    }

    public void addFact(final Fact fact) {
        this.facts.add(fact);
    }

    public Optional<Fact> searchFactByName(final String name) {
        Fact foundedFact = null;
        FACT_LOOP: for (final Fact fact : this.facts) {
            if (fact.getName().equals(name)) {
                foundedFact = fact;
                break FACT_LOOP;
            }
        }
        return Optional.ofNullable(foundedFact);
    }

    public Optional<Object> retrieveValueByName(final String name) {
        Optional<Fact> foundedFact = this.searchFactByName(name);
        return Optional.ofNullable(foundedFact.map(Fact::getValue).orElse(null));
    }
        

    public List<Fact> getFacts() {
        return this.facts;
    }

    public void clear() {
        this.facts.clear();
    }

}
