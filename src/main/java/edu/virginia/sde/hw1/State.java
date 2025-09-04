package edu.virginia.sde.hw1;

public class State {
    public String name;
    public int population;
    public int representative;
    public int remainder;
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
    public void changeRemainder(int remainder) {
        this.remainder = remainder;
    }
}
