package io.tince.interview_prep.sliding_window;

/**
 * LC 209: Minimum Size Subarray Sum
 * <p>
 * Given an array of positive integers nums and a positive integer target,
 * return the minimal length of a contiguous subarray whose sum is greater than or equal to target.
 * If there is no such subarray, return 0.
 *
 * target=7, [2,3,1,2,4,3] → 2
 * target=4, [1,4,4] → 1
 * target=11, [1,1,1,1,1,1,1,1] → 0
 */
public class MinSizeSubarraySum {
    static void main() {
        System.out.println(minSubArrayLen(7, new int[]{2, 3, 1, 2, 4, 3}));
        System.out.println(minSubArrayLen(4, new int[]{1,4,4}));
        System.out.println(minSubArrayLen(11, new int[]{1,1,1,1,1,1,1,1}));
    }


    public static int minSubArrayLen(int target, int[] nums) {
        int minLength = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            int sum = 0;
            for (int j = i; j < nums.length; j++) {
                sum += nums[j];
                if (sum >= target) {
                    minLength = Math.min(minLength, j - i + 1);
                    break;
                }
            }
        }
        return minLength != Integer.MAX_VALUE ? minLength : 0;
    }
}
