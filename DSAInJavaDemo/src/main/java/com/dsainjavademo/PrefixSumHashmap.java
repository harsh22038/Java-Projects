package com.dsainjavademo;
import java.util.*;

public class PrefixSumHashmap {
    public static int getLongestSubarray(int[] a, int k) {
        int max = 0;
        int sum = 0;
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < a.length; i++) {
            sum += a[i];

            if (sum == k) {
                max = Math.max(max, i + 1);
            }

            int rem = sum - k;
            if (map.containsKey(rem)) {
                int ind = map.get(rem);
                max = Math.max(max, i - ind);
            }

            if (!map.containsKey(sum)) {
                map.put(sum, i);
            }
        }

        return max;
    }

    public static void main(String[] args) {
        int[] arr = {1, -1, 5, -2, 3};
        int k = 3;
        System.out.println("Length of longest subarray: " + getLongestSubarray(arr, k));
    }
}
