package io.tince.interview_prep.hashmap;

import java.util.*;

/**
 * Two Sum
 * <p>
 * Given an array of integers nums and an integer target, return the
 * indices of the two numbers such that they add up to target.
 * Each input has exactly one solution, and you may not use the same
 * element twice. The order of the returned indices does not matter.
 * <p>
 * Input:  nums = [2, 7, 11, 15], target = 9   ->  [0, 1]
 * Input:  nums = [3, 2, 4],      target = 6   ->  [1, 2]
 * Input:  nums = [3, 3],         target = 6   ->  [0, 1]
 *
 */
public class TwoSum {
    static void main() {
        System.out.println(Arrays.toString(calculateTwoSumOptimal(new int[]{2, 7, 11, 15}, 9)));
        System.out.println(Arrays.toString(calculateTwoSumOptimal(new int[]{3, 2, 4}, 6)));
        System.out.println(Arrays.toString(calculateTwoSumOptimal(new int[]{3, 3}, 6)));
        System.out.println(Arrays.toString(calculateTwoSumOptimal(new int[]{3, 5, 3}, 6)));
        System.out.println(Arrays.toString(calculateTwoSumOptimal(new int[]{1, 4, 8, 5}, 6)));
    }

    public static int[] calculateTwoSumBruteForce(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int y = i + 1; y < nums.length; y++) {
                int result = nums[i] + nums[y];
                if (result == target) {
                    return new int[]{i, y};
                }
            }
        }
        return new int[]{};
    }

    public static int[] calculateTwoSumOptimal(int[] nums, int target) {
        Map<Integer, Integer> numberIndexMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            Integer index = numberIndexMap.get(complement);
            if (index != null) {
                return new int[]{index, i};
            }
            numberIndexMap.put(nums[i], i);
        }
        return new int[]{};
    }
}