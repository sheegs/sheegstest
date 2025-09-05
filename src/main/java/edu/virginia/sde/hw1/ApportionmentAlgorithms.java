package edu.virginia.sde.hw1;

import java.util.ArrayList;
import java.util.PriorityQueue;

// Either in these algorithms or in the main method or in reader or make a new method to catch problems
// e.g. representative count is less than number of states, missing columns, etc.
// To do: check my math by comparing examples to work of a calculator

public class ApportionmentAlgorithms {
    public static int hamiltonAlg(ArrayList<State> states, int representatives) {
        //performs the Hamilton algorithm
        int population = 0;
        for (State state : states) {
            population += state.getPopulation();
        }
        double avg_rep = (double) population / (double) representatives;
        PriorityQueue<State> states_remainder = new PriorityQueue<>();
        int total_rep = 0;
        int reps;
        double remainder;
        for (State state : states) {
            //divides reps equally and saves remainder
            remainder = state.getPopulation() / avg_rep;
            reps = (int) remainder;
            remainder = remainder - (double) reps;
            state.setPriority(remainder);
            state.setReps(reps);
            total_rep += reps;
        }
        states_remainder.addAll(states);
        int number_left = representatives - total_rep;
        for (int i = 0; i < number_left; i++) {
            // gives extra to highest remainder
            State new_state = states_remainder.poll();
            new_state.incrementReps();
        }
        return 0;
    }

    public static int hamiltonAlg(ArrayList<State> states) {
        // default parameter of 435
        return hamiltonAlg(states, 435);
    }

    public static int huntingtonHillAlg(ArrayList<State> states, int representatives) {
        // performs the Huntington-Hill Algorithm
        int reps_left = representatives - states.size();
        for (State state : states) {
            state.incrementReps();
            state.setPriority(calculatePriority(state));
        }
        PriorityQueue<State> states_priority = new PriorityQueue<>();
        states_priority.addAll(states);
        while (reps_left > 0) {
            State cur_state = states_priority.poll();
            cur_state.incrementReps();
            reps_left--;
            cur_state.setPriority(calculatePriority(cur_state));
            states_priority.add(cur_state);
        }
        return 0;
    }

    public static int huntingtonHillAlg(ArrayList<State> states) {
        return huntingtonHillAlg(states, 435);
    }

    public static double calculatePriority(State state) {
        // calculates priority for the Huntington-Hill algorithm
        double prio;
        prio = (double) state.getPopulation() / Math.sqrt(state.getReps() * (state.getReps() + 1));
        return prio;
    }
//    public static void main(String[]args){
//        ArrayList<State> states = new ArrayList<>();
//        State Virginia = new State("Virginia", 100000);
//        State Texas = new State("Texas", 10000);
//        states.add(Virginia);
//        states.add(Texas);
//        huntingtonHillAlg(states, 43);
//    }
}
