package edu.virginia.sde.hw1;

import java.util.*;

import static edu.virginia.sde.hw1.SheetHandling.*;
import static edu.virginia.sde.hw1.ApportionmentAlgorithms.*;

public class Main {
    // TO DO: take in command line arguments for number of representatives, filename, Hamilton, etc.
    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Error: You have provided no input file. Please provide one according to the following rule.");
            System.err.println("Usage: java -jar Apportionment.jar <filename> [numReps] [--hamilton]");
            System.exit(1);
        }
        else if (args.length == 1) {
            String filename = args[0];
        } else if (args.length == 2) {
            try {
                int numRepresentatives = Integer.parseInt(args[1]);
                if (numRepresentatives <= 0) {
                    System.err.println("Error: You provided zero or a negative value for the number of representatives.");
                    System.err.println("The number of representatives must be positive.");
                    System.exit(1);
                }
            } catch (NumberFormatException e) {
                System.err.println("Error: You provided an invalid number format for representatives.");
                System.exit(1);
            }
        } else if  (args.length == 3) {
            String filename = args[0];
            try {
                int numRepresentatives = Integer.parseInt(args[1]);
                if (numRepresentatives <= 0) {
                    System.err.println("Error: You provided zero or a negative value for the number of representatives.");
                    System.err.println("The number of representatives must be positive.");
                    System.exit(1);
                }
            } catch (NumberFormatException e) {
                System.err.println("Error: You provided an invalid number format for representatives.");
                System.exit(1);
            }
            if (args[2].equals("--hamilton")) {
                boolean isHamilton = true;
            } else {
                System.err.println("Error: You provided an invalid format for if you're using the Hamilton algorithm.");
                System.err.println("The format must be as follows: --hamilton");
                System.exit(1);
            }
            String isHamilton = args[2];
        } else {
            System.err.println("Error: You have inserted too many arguments. Please insert up to three arguments.");
            System.exit(1);
        }

        System.out.println("Does this work");
        // Initial testing to see if all the programs work together
        String filename = "statePopulations.csv";
        System.out.println(System.getProperty("user.dir"));
        ArrayList<State> states = readCSV(filename);
        System.out.println("The following are the states with their populations.");
        System.out.println(states);
        System.out.println("The following are states applied via the Huntingon Hill Algorithm.");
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
