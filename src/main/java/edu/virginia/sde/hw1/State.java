package edu.virginia.sde.hw1;

public class State implements Comparable<State> {
    // class for objects for each of our states
    public String name;
    public int population;
    public int representative;
    public double priority;
    public State(String name, int population, int representative) {
        // this simply allows you to instantiate a new state with the number of representatives, but this
        // is generally not needed
        this.name = name;
        this.population = population;
        this.representative = representative;
    }
    public State(String name, int population) {
        //overloaded constructor, more likely to use
        this(name, population, 0);
    }

    @Override
    public String toString() {
        // so we can just print each State object at the end
        String output;
        output = this.name + " - " + this.representative;
        return output;
    }
    //mutator methods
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
    // getter methods
    public int getPopulation() {
        return population;
    }
    public int getReps() {
        return representative;
    }
    public String getName() {
        return name;
    }
    // natural ordering for comparable, priority queue
    @Override
    public int compareTo(State o) {
        if (this.priority > o.priority) return -1;
        if (this.priority < o.priority) return 1;
        return 0;
    }
    // allows main method to run different algorithms for testing by clearing the state values
    public void clear() {
        this.representative = 0;
        this.priority = 0;
    }
}
