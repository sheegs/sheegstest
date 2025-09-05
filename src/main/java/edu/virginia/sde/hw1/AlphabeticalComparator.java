package edu.virginia.sde.hw1;

import java.util.Comparator;

public class AlphabeticalComparator implements Comparator<State> {
// Use: to order PriorityQueue for printing states alphabetically
    @Override
    public int compare(State o1, State o2) {
        return CharSequence.compare(o1.getName(), o2.getName());
    }
}
