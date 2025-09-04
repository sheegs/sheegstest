package edu.virginia.sde.hw1;

import java.util.ArrayList;
import java.util.PriorityQueue;

public class ApportionmentAlgorithms {
    public static int hamiltonAlg(ArrayList<State> states, int population, int representatives) {
        double avg_rep = (double) population / (double) representatives;
        PriorityQueue<State> states_remainder = new PriorityQueue<>();
        int total_rep = 0;
        int reps;
        double remainder;
        for (State state : states) {
            remainder = state.getPopulation() / avg_rep;
            reps = (int) remainder;
            remainder = remainder - (double) reps;
            state.changePriority(remainder);
            states_remainder.add(state);
            state.changeReps(reps);
            total_rep += reps;
        }
        states_remainder.addAll(states);
        int number_left = representatives - total_rep;
        for (int i = 0; i < number_left; i++) {
            State new_state = states_remainder.poll();
            new_state.incrementReps();
        }
        return 0;
    }

    public static int hamiltonAlg(ArrayList<State> states, int population) {
        return hamiltonAlg(states, population, 435);
    }

    public static int huntingtonHillAlg(ArrayList<State> states, int population, int representatives) {
        int reps_left = representatives - states.size();
        for (State state : states) {
            state.incrementReps();
            state.changePriority(calculatePriority(state, reps_left));
        }
        PriorityQueue<State> states_priority = new PriorityQueue<>();
        states_priority.addAll(states);
        while (reps_left > 0) {
            State cur_state = states_priority.poll();
            cur_state.incrementReps();
            reps_left--;
            cur_state.changePriority(calculatePriority(cur_state, reps_left));
            states_priority.add(cur_state);
        }
        return 0;
    }

    public static int huntingtonHillAlg(ArrayList<State> states, int population) {
        return huntingtonHillAlg(states, population, 435);
    }

    public static double calculatePriority(State state, int representatives_left) {
        double prio;
        prio = (double) state.getPopulation() / (double) Math.sqrt(representatives_left * (representatives_left + 1));
        return prio;
    }
}
