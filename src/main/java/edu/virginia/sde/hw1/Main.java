package edu.virginia.sde.hw1;

import java.util.*;

import static edu.virginia.sde.hw1.SheetHandling.*;
import static edu.virginia.sde.hw1.ApportionmentAlgorithms.*;

public class Main {
    public static void main(String[] args) {
        String filename = "statePopulations.csv";
        System.out.println(System.getProperty("user.dir"));
        ArrayList<State> states = readCSV(filename);
        huntingtonHillAlg(states);
        AlphabeticalComparator comparator = new AlphabeticalComparator();
        PriorityQueue<State> print_states = new PriorityQueue<>(states.size(), comparator);
        print_states.addAll(states);
        while (!print_states.isEmpty()) {
            System.out.println(print_states.poll());
        }
        for (State state : states) {
            state.clear();
        }
        System.out.println();
        hamiltonAlg(states);
        print_states = new PriorityQueue<>(states.size(), comparator);
        print_states.addAll(states);
        while (!print_states.isEmpty()) {
            System.out.println(print_states.poll());
        }
    }
}
