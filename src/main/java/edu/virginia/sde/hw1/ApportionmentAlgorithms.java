package edu.virginia.sde.hw1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.PriorityQueue;

public class ApportionmentAlgorithms {
    public int hamiltonAlg(ArrayList<State> states, int population, int representatives) {
        float avg_rep = (float) population / (float) representatives;
        PriorityQueue<State> states_remainder = new PriorityQueue<>();
        int total_rep = 0;
        int reps;
        float remainder;
        for (State state: states) {
            remainder = state.getPopulation()/avg_rep;
            reps = (int) remainder;
            remainder = remainder - (float) reps;
            state.changeRemainder(remainder);
            states_remainder.add(state);
            state.changeReps(reps);
            total_rep += reps;
        }
        int number_left = representatives - total_rep;
        for (int i = 0; i < number_left; i++) {
            State new_state = states_remainder.poll();
            new_state.changeReps(new_state.getReps()+1);
        }
        return 0;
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
