package edu.virginia.sde.hw1;

import java.util.ArrayList;
import java.util.HashMap;

public class ApportionmentAlgorithms {
    public int hamiltonAlg(ArrayList<State> states, int representatives) {
        for (State state: states) {
            state.representative = representatives;
        }
    }
    public int huntingtonHillAlg(ArrayList<State> states, int representatives) {

    }
}
