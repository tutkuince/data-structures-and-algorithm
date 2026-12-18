package io.tince.interview_prep.hashmap;

import java.util.Arrays;

/**
 * Two Sum II: Input Array is Sorted
 * <p>
 * Given a 1-indexed array of integers numbers that is already sorted
 * in non-decreasing order, find two numbers such that they add up to
 * a specific target number. Return the indices of the two numbers
 * (1-indexed) as an array of length 2.
 * <p>
 * Each input has exactly one solution, and you may not use the same
 * element twice.
 * <p>
 * Your solution must use only constant extra space.
 * <p>
 * Input:  numbers = [2, 7, 11, 15], target = 9   ->  [1, 2]
 * Input:  numbers = [2, 3, 4],      target = 6   ->  [1, 3]
 * Input:  numbers = [-1, 0],        target = -1  ->  [1, 2]
 *
 */
public class TwoSumII {
    static void main() {
        System.out.println(Arrays.toString(twoSum(new int[]{2, 7, 11, 15}, 9)));
        System.out.println(Arrays.toString(twoSum(new int[]{2, 3, 4}, 6)));
        System.out.println(Arrays.toString(twoSum(new int[]{-1, 0}, -1)));
    }

    public static int[] twoSum(int[] numbers, int target) {
        if (numbers == null || numbers.length < 2) {
            return new int[]{};
        }

        int left = 0;
        int right = numbers.length - 1;
        while (left < right) {
            int total = numbers[right] + numbers[left];
            if (total == target) {
                return new int[]{left + 1, right + 1};
            } else if (total > target) {
                right--;
            } else {
                left++;
            }
        }
        return new int[]{};
    }
}
