package edu.virginia.sde.hw1;

import java.util.ArrayList;
import java.util.HashMap;

public class ApportionmentAlgorithms {
    public int hamiltonAlg(ArrayList<State> states, int population, int representatives) {
        int reps = 0;
        for (State state: states) {
            state.changeReps(reps);
        }
    }
    public int hamiltonAlg(ArrayList<State> states, int population) {
        return hamiltonAlg(states, population, 435);
    }
    public int huntingtonHillAlg(ArrayList<State> states, int population, int representatives) {

    }
    public int huntingtonHillAlg(ArrayList<State> states, int population) {
        return huntingtonHillAlg(states, population, 435);
    }
}
