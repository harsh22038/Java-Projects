package com.dsainjavademo;

 class KnapsackDynamicProgramming {
    
    // Dynamic Programming Approach (Bottom-up)
    public static int knapsackDP(int[] weights, int[] values, int capacity) {
        int n = weights.length;
        // Create a 2D DP table
        int[][] dp = new int[n + 1][capacity + 1];
        
        // Build the table in bottom-up manner
        for (int i = 0; i <= n; i++) {
            for (int w = 0; w <= capacity; w++) {
                if (i == 0 || w == 0) {
                    dp[i][w] = 0;
                } else if (weights[i - 1] <= w) {
                    // Max of including or excluding current item
                    dp[i][w] = Math.max(
                        values[i - 1] + dp[i - 1][w - weights[i - 1]], // include item
                        dp[i - 1][w] // exclude item
                    );
                } else {
                    // Current item cannot be included
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }
        
        return dp[n][capacity];
    }
    
    // Space Optimized Dynamic Programming (1D array)
    public static int knapsackDPOptimized(int[] weights, int[] values, int capacity) {
        int n = weights.length;
        int[] dp = new int[capacity + 1];
        
        for (int i = 0; i < n; i++) {
            // Traverse from right to left to avoid using updated values
            for (int w = capacity; w >= weights[i]; w--) {
                dp[w] = Math.max(dp[w], dp[w - weights[i]] + values[i]);
            }
        }
        
        return dp[capacity];
    }
    
    // Recursive Approach (with memoization)
    public static int knapsackRecursive(int[] weights, int[] values, int capacity) {
        int n = weights.length;
        // Memoization table
        int[][] memo = new int[n][capacity + 1];
        
        // Initialize memo table with -1
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= capacity; j++) {
                memo[i][j] = -1;
            }
        }
        
        return knapsackRecursiveHelper(weights, values, n - 1, capacity, memo);
    }
    
    private static int knapsackRecursiveHelper(int[] weights, int[] values, 
                                             int index, int capacity, int[][] memo) {
        // Base case
        if (index < 0 || capacity <= 0) {
            return 0;
        }
        
        // Check if already computed
        if (memo[index][capacity] != -1) {
            return memo[index][capacity];
        }
        
        // If current item's weight is more than capacity, skip it
        if (weights[index] > capacity) {
            memo[index][capacity] = knapsackRecursiveHelper(weights, values, 
                                                          index - 1, capacity, memo);
        } else {
            // Find maximum of including or excluding current item
            int include = values[index] + knapsackRecursiveHelper(weights, values, 
                                                                index - 1, 
                                                                capacity - weights[index], 
                                                                memo);
            int exclude = knapsackRecursiveHelper(weights, values, index - 1, capacity, memo);
            
            memo[index][capacity] = Math.max(include, exclude);
        }
        
        return memo[index][capacity];
    }
    
    // Pure Recursive Approach (without memoization - inefficient for large inputs)
    public static int knapsackPureRecursive(int[] weights, int[] values, int capacity, int index) {
        // Base case
        if (index < 0 || capacity <= 0) {
            return 0;
        }
        
        // If current item's weight is more than capacity, skip it
        if (weights[index] > capacity) {
            return knapsackPureRecursive(weights, values, capacity, index - 1);
        } else {
            // Find maximum of including or excluding current item
            int include = values[index] + knapsackPureRecursive(weights, values, 
                                                              capacity - weights[index], 
                                                              index - 1);
            int exclude = knapsackPureRecursive(weights, values, capacity, index - 1);
            
            return Math.max(include, exclude);
        }
    }
    
    // Method to print the items included in the optimal solution (for DP approach)
    public static void printKnapsackItems(int[] weights, int[] values, int capacity) {
        int n = weights.length;
        int[][] dp = new int[n + 1][capacity + 1];
        
        // Build the DP table
        for (int i = 0; i <= n; i++) {
            for (int w = 0; w <= capacity; w++) {
                if (i == 0 || w == 0) {
                    dp[i][w] = 0;
                } else if (weights[i - 1] <= w) {
                    dp[i][w] = Math.max(
                        values[i - 1] + dp[i - 1][w - weights[i - 1]], 
                        dp[i - 1][w]
                    );
                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }
        
        // Backtrack to find which items were selected
        int w = capacity;
        System.out.println("Items included in the knapsack:");
        for (int i = n; i > 0 && w > 0; i--) {
            if (dp[i][w] != dp[i - 1][w]) {
                System.out.println("Item " + (i - 1) + " - Weight: " + weights[i - 1] + 
                                 ", Value: " + values[i - 1]);
                w -= weights[i - 1];
            }
        }
    }
    
    // Main method to test the implementations
    public static void main(String[] args) {
        int[] weights = {10, 20, 30};
        int[] values = {60, 100, 120};
        int capacity = 50;
        
        System.out.println("Weights: " + java.util.Arrays.toString(weights));
        System.out.println("Values: " + java.util.Arrays.toString(values));
        System.out.println("Capacity: " + capacity);
        System.out.println();
        
        // Test Dynamic Programming approach
        long startTime = System.nanoTime();
        int dpResult = knapsackDP(weights, values, capacity);
        long dpTime = System.nanoTime() - startTime;
        System.out.println("DP Result: " + dpResult);
        System.out.println("DP Time: " + dpTime + " nanoseconds");
        System.out.println();
        
        // Test Space Optimized DP
        startTime = System.nanoTime();
        int dpOptResult = knapsackDPOptimized(weights, values, capacity);
        long dpOptTime = System.nanoTime() - startTime;
        System.out.println("DP Optimized Result: " + dpOptResult);
        System.out.println("DP Optimized Time: " + dpOptTime + " nanoseconds");
        System.out.println();
        
        // Test Recursive approach with memoization
        startTime = System.nanoTime();
        int recursiveResult = knapsackRecursive(weights, values, capacity);
        long recursiveTime = System.nanoTime() - startTime;
        System.out.println("Recursive (with memoization) Result: " + recursiveResult);
        System.out.println("Recursive Time: " + recursiveTime + " nanoseconds");
        System.out.println();
        
        // Test Pure Recursive approach (only for small inputs)
        startTime = System.nanoTime();
        int pureRecursiveResult = knapsackPureRecursive(weights, values, capacity, weights.length - 1);
        long pureRecursiveTime = System.nanoTime() - startTime;
        System.out.println("Pure Recursive Result: " + pureRecursiveResult);
        System.out.println("Pure Recursive Time: " + pureRecursiveTime + " nanoseconds");
        System.out.println();
        
        // Print the items included in optimal solution
        printKnapsackItems(weights, values, capacity);
    }
}
