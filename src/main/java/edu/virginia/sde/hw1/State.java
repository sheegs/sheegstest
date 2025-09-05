package edu.virginia.sde.hw1;

public class State implements Comparable<State> {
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
    public void setReps(int reps) {
        this.representative = reps;
    }
    public void setPopulation(int population) {
        this.population = population;
    }
    public void setRepresentative(int representative) {
        this.representative = representative;
    }
    public void incrementReps() {
        this.representative++;
    }
    public void setPriority(double prio) {
        this.priority = prio;
    }
    public int getPopulation() {
        return population;
    }
    public int getReps() {
        return representative;
    }
    @Override
    public boolean equals(Object obj) {
        return false;
    }

    @Override
    public int compareTo(State o) {
        if (this.priority > o.priority) return -1;
        if (this.priority < o.priority) return 1;
        return 0;
    }

    public String getName() {
        return name;
    }

    public void clear() {
        this.representative = 0;
        this.priority = 0;
    }
}
