package com.practice;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Exercise13NextGreaterElementI {

    /*
     * Exercise 13: Next Greater Element I
     *
     * Source: https://leetcode.com/problems/next-greater-element-i/
     * Original difficulty: Easy
     *
     * Task:
     * nums1 contains distinct values selected from the distinct values in
     * nums2. For every value in nums1, find the first larger value appearing
     * to its right in nums2. Return -1 for a value that has no larger value
     * to its right. Return the answers in nums1's original order.
     *
     * Examples:
     *   nums1 = [4, 1, 2], nums2 = [1, 3, 4, 2]
     *   return [-1, 3, -1]
     *
     *   nums1 = [2, 4], nums2 = [1, 2, 3, 4]
     *   return [3, -1]
     *
     * Constraints:
     * - 1 <= nums1.length <= nums2.length <= 1_000
     * - 0 <= nums1[i], nums2[i] <= 10_000
     * - Each array contains distinct values
     * - Every value in nums1 also appears in nums2
     * - Aim for O(nums1.length + nums2.length) runtime
     */
    public static int[] nextGreaterElements(int[] nums1, int[] nums2) {

        Map<Integer, Integer> numsTwoIndexes = new HashMap<>();
        for(int i = 0; i < nums2.length; i++){
            numsTwoIndexes.put(nums2[i],i );
        }

        int[] results = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            boolean found = false;

            for(int j =numsTwoIndexes.get(nums1[i]); j< nums2.length;j++){
                if (nums1[i]<nums2[j]){
                    if(!found) {
                        results[i] = nums2[j];
                    }
                    found=true;

                }

            }

            if(!found){
                results[i]=-1;
            }


        }
        return results;
    }

    private static void runCase(
            String name,
            int[] nums1,
            int[] nums2,
            int[] expected) {
        int[] actual = nextGreaterElements(nums1, nums2);
        boolean passed = Arrays.equals(expected, actual);

        System.out.println((passed ? "PASS" : "FAIL") + " - " + name);
        System.out.println("  expected: " + Arrays.toString(expected));
        System.out.println("  actual:   " + Arrays.toString(actual));
    }

    public static void main(String[] args) {
        runCase(
                "mixed answers",
                new int[] {4, 1, 2},
                new int[] {1, 3, 4, 2},
                new int[] {-1, 3, -1});

        runCase(
                "increasing second array",
                new int[] {2, 4},
                new int[] {1, 2, 3, 4},
                new int[] {3, -1});

        runCase(
                "single value",
                new int[] {7},
                new int[] {7},
                new int[] {-1});

        runCase(
                "strictly decreasing second array",
                new int[] {5, 3, 1},
                new int[] {5, 3, 1},
                new int[] {-1, -1, -1});

        runCase(
                "answers follow nums1 order",
                new int[] {2, 1},
                new int[] {1, 2, 3},
                new int[] {3, 2});

        runCase(
                "greater value is not adjacent",
                new int[] {1, 4},
                new int[] {1, 3, 2, 4},
                new int[] {3, -1});

        runCase(
                "constraint boundary values",
                new int[] {0, 10_000},
                new int[] {0, 10_000},
                new int[] {10_000, -1});
    }
}
