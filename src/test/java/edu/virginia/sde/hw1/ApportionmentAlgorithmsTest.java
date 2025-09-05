package edu.virginia.sde.hw1;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class ApportionmentAlgorithmsTest {
    // TO DO: set up better tests. perform calculations by hand to get values to test algorithms
    // make more tests for edge cases
    static ArrayList<State> states = new ArrayList<>();
    static State Virginia = new State("Virginia", 100000);
    static State Texas = new State("Texas", 10000);
    @BeforeAll
    static void setUpBeforeClass() throws Exception {
        states.add(Virginia);
        states.add(Texas);
    }
    @AfterEach
    void tearDownAfterClass() throws Exception {
        for (State state : states) {
            state.setReps(0);
            state.setPriority(0);
            state.setRepresentative(0);
        }
    }
    @Test
    void hamiltonAlg() {
        ApportionmentAlgorithms.hamiltonAlg(states, 43);
        assertEquals(40, Virginia.getReps(), "Incorrect representative count");
    }

    @Test
    void testHamiltonAlg() {
        ApportionmentAlgorithms.hamiltonAlg(states);
        assertEquals(396, Virginia.getReps(), "Incorrect representative count");
    }

    @Test
    void huntingtonHillAlg() {
        ApportionmentAlgorithms.huntingtonHillAlg(states, 43);
        assertEquals(42, Virginia.getReps(), "Incorrect representative count");
    }

    @Test
    void testHuntingtonHillAlg() {
    }

    @Test
    void calculatePriority() {
    }
}