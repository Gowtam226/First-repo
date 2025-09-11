package com.automation.practise;

import java.util.ArrayList;
import java.util.List;

public class IBMONe {

    // Function to calculate the minimum number of swaps
    public static int minSwaps(String components) {
        int n = components.length();
        List<Integer> cPositions = new ArrayList<>();

        // Collect positions of all 'C's
        for (int i = 0; i < n; i++) {
            if (components.charAt(i) == 'C') {
                cPositions.add(i);
            }
        }

        // Total number of 'C's
        int totalC = cPositions.size();
        if (totalC == 0 || totalC == n) return 0; // Already grouped

        // Circular array logic to account for wrap-around
        List<Integer> extendedPositions = new ArrayList<>(cPositions);
        for (int pos : cPositions) {
            extendedPositions.add(pos + n);
        }

        // Find minimum swaps required to form a block of 'C's
        int minSwaps = Integer.MAX_VALUE;
        for (int i = 0; i < cPositions.size(); i++) {
            int mid = i + totalC / 2; // Midpoint for optimal grouping
            int currentSwaps = 0;
            for (int j = 0; j < totalC; j++) {
                currentSwaps += Math.abs(extendedPositions.get(i + j) - extendedPositions.get(mid) - (j - totalC / 2));
            }
            minSwaps = Math.min(minSwaps, currentSwaps);
        }

        return minSwaps;
    }

    public static void main(String[] args) {
        String components = "CNCN"; // Example input
        System.out.println("Minimum number of swaps required: " + minSwaps(components));
    }
}

