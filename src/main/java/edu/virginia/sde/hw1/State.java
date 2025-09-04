package edu.virginia.sde.hw1;

import java.util.Comparator;

public class State implements Comparator<State> {
    public String name;
    public int population;
    public int representative;
    public float remainder;
    public State(String name, int population, int representative) {
        this.name = name;
        this.population = population;
        this.representative = representative;
    }
    public State(String name, int population) {
        this(name, population, 0);
    }

    @Override
    public String toString() {
        String output;
        output = this.name + " - " + this.representative;
        return output;
    }
    public void changeReps(int reps) {
        this.representative = reps;
    }
    public void changeRemainder(float remainder) {
        this.remainder = remainder;
    }
    public int getPopulation() {
        return population;
    }
    public int getReps() {
        return representative;
    }

    @Override
    public int compare(State o1, State o2) {
        if (o1.representative > o2.representative) return 1;
        if (o1.representative < o2.representative) return -1;
        return 0;
    }

    @Override
    public boolean equals(Object obj) {
        return false;
    }
}
