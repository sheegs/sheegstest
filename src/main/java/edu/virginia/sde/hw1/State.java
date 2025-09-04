package edu.virginia.sde.hw1;

import java.util.Comparator;

public class State implements Comparator<State> {
    public String name;
    public int population;
    public int representative;
    public double priority;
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
    public void incrementReps() {
        this.representative++;
    }
    public void changePriority(double prio) {
        this.priority = prio;
    }
    public int getPopulation() {
        return population;
    }
    public int getReps() {
        return representative;
    }

    @Override
    public int compare(State o1, State o2) {
        return Double.compare(o1.priority, o2.priority);
    }

    @Override
    public boolean equals(Object obj) {
        return false;
    }
}
