package fr.ipi.ia;

public interface Fact {
    String getName();
    Object getValue();
    int getLevel();
    void setLevel(int level);
    String getQuestion();
}
