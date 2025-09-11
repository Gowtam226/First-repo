package com.automation.practise;

import java.util.*;

class Result {
    public static int minCycles(int n, int[] originalStorage, int[] relactoredStorage) {
        // Create a list of file indices sorted by original storage size
        List<Integer> indices = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            indices.add(i);
        }
        indices.sort(Comparator.comparingInt(i -> originalStorage[i]));

        int totalCycles = 0;
        int currentCycle = 0;

        for (int index : indices) {
            int relactoredSize = relactoredStorage[index];
            if (relactoredSize > currentCycle) {
                currentCycle = relactoredSize;
            }
            totalCycles += currentCycle;
        }

        return totalCycles;
    }

    public static void main(String[] args) {
        int n = 4;
        int[] originalStorage = {2, 8, 4, 6};
        int[] relactoredStorage = {1, 2, 3, 3};

        System.out.println("Minimum cycles: " + minCycles(n, originalStorage, relactoredStorage));
    }
}