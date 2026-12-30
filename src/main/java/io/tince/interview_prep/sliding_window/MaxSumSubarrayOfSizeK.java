package io.tince.interview_prep.sliding_window;

/**
 * Max Sum Subarray of Size K
 * <p>
 * Maximum Sum Subarray of Size K. Given an integer array nums and an integer k, return the maximum sum of any contiguous subarray of length k.
 * If k is invalid (k < 1 or k > nums.length) or nums is null, throw IllegalArgumentException.
 * <p>
 * [2, 1, 5, 1, 3, 2], k = 3 → 9 (5 + 1 + 3)
 * [2, 3, 4, 1, 5], k = 2 → 7 (3 + 4)
 * [-1, -2, -3, -4], k = 2 → -3
 * [5], k = 1 → 5
 */
public class MaxSumSubarrayOfSizeK {
    static void main() {
        System.out.println(maxSumSubarrayWindow(new int[]{2, 1, 5, 1, 3, 2}, 3));
        System.out.println(maxSumSubarray(new int[]{2, 3, 4, 1, 5}, 2));
        System.out.println(maxSumSubarray(new int[]{-1, -2, -3, -4}, 2));
        System.out.println(maxSumSubarray(new int[]{5}, 1));
    }

    public static int maxSumSubarray(int[] nums, int k) {
        if (nums == null || k < 1 || k > nums.length) {
            throw new IllegalArgumentException();
        }
        int result = Integer.MIN_VALUE;

        for (int i = 0; i <= nums.length - k; i++) {
            int sum = 0;
            for (int j = i; j < k + i; j++) {
                sum += nums[j];
            }
            result = Math.max(sum, result);
        }
        return result;
    }

    // 2, 1, 5, 1, 3, 2
    public static int maxSumSubarrayWindow(int[] nums, int k) {
        if (nums == null || k < 1 || k > nums.length) {
            throw new IllegalArgumentException();
        }

        int windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }
        int result = windowSum;
        for (int i = k; i < nums.length; i++) {
            windowSum += nums[i];
            windowSum -= nums[i - k];
            result = Math.max(result, windowSum);
        }
        return result;
    }
}
