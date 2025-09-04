package edu.virginia.sde.hw1;

import java.util.ArrayList;
import java.util.HashMap;

public class ApportionmentAlgorithms {
    public int hamiltonAlg(ArrayList<State> states, int population, int representatives) {
        float avg_rep = (float) population / (float) representatives;
        ArrayList<State> states_remainder = new ArrayList<>(2);
        int reps = 0;
        float remainder;
        float greatest_remainder = 0;
        float second_remainder = 0;
        for (State state: states) {
            remainder = state.getPopulation()/avg_rep;
            reps = (int) remainder;
            remainder = remainder - (float) reps;
            state.changeRemainder(remainder);
            if(remainder > greatest_remainder){
                if (!states_remainder.isEmpty()) {
                    states_remainder.remove(0);
                }
                states_remainder.add(0,state);
                second_remainder = greatest_remainder;
                greatest_remainder = remainder;
            } else if (remainder > second_remainder){
                if (states_remainder.size() == 2) {
                    states_remainder.remove(1);
                }
                states_remainder.add(1,state);
                second_remainder = remainder;
            }
            state.changeReps(reps);
        }
        for (State state: states_remainder) {
            state.changeReps(state.getReps()+1);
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
