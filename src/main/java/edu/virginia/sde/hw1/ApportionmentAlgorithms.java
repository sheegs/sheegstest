package edu.virginia.sde.hw1;

import java.util.ArrayList;
import java.util.PriorityQueue;

public class ApportionmentAlgorithms {
    public int hamiltonAlg(ArrayList<State> states, int population, int representatives) {
        double avg_rep = (double) population / (double) representatives;
        PriorityQueue<State> states_remainder = new PriorityQueue<>();
        int total_rep = 0;
        int reps;
        double remainder;
        for (State state: states) {
            remainder = state.getPopulation()/avg_rep;
            reps = (int) remainder;
            remainder = remainder - (double) reps;
            state.changePriority(remainder);
            states_remainder.add(state);
            state.changeReps(reps);
            total_rep += reps;
        }
        int number_left = representatives - total_rep;
        for (int i = 0; i < number_left; i++) {
            State new_state = states_remainder.poll();
            new_state.incrementReps();
        }
        return 0;
    }
    public int hamiltonAlg(ArrayList<State> states, int population) {
        return hamiltonAlg(states, population, 435);
    }
    public int huntingtonHillAlg(ArrayList<State> states, int population, int representatives) {
        for (State state: states) {
            state.incrementReps();
        }
        int reps_left = representatives - states.size();
        PriorityQueue<State> states_priority = new PriorityQueue<>();
        states_priority.addAll(states);

    }
    public int huntingtonHillAlg(ArrayList<State> states, int population) {
        return huntingtonHillAlg(states, population, 435);
    }
    public double calculatePriority(State state, int representatives_left) {

    }
