package io.tince.interview_prep.two_pointers;

import java.util.HashSet;
import java.util.Set;

/**
 * Remove Duplicates from Sorted Array (LC 26). Given an integer array nums sorted in non-decreasing order,
 * remove the duplicates in-place so that each unique element appears only once.
 * The relative order must stay the same. Return k, the number of unique elements.
 * The first k elements of nums must hold the unique values. What remains after the first k elements does not matter.
 * <p>
 * [1, 1, 2] → 2, nums = [1, 2, _]
 * [0, 0, 1, 1, 1, 2, 2, 3, 3, 4] → 5, nums = [0, 1, 2, 3, 4, _, _, _, _, _]
 * <p>
 * Constraints: 1 <= nums.length <= 3 * 10^4.
 *
 */
public class RemoveDuplicates {
    static void main() {
        int[] nums1 = new int[]{1, 1, 2};
        int[] nums2 = new int[]{0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        System.out.println(removeDuplicates2(nums1));
        System.out.println(removeDuplicates(nums2));
    }

    public static int removeDuplicates(int[] nums) {
        Set<Integer> numbers = new HashSet<>();
        int counter = 0;
        for (int i = 0; i < nums.length; i++) {
            if (numbers.add(nums[i])) {
                nums[counter++] = nums[i];
            }
        }
        return counter;
    }

    // [0, 0, 1, 1, 1, 2, 2, 3, 3, 4]
    // [1, 1, 2]
    public static int removeDuplicates2(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        int slow = 0;
        int fast = 1;
        while (fast < nums.length) {
            if (nums[slow] != nums[fast]) {
                slow++;
                nums[slow] = nums[fast];
            }
            fast++;
        }
        return slow + 1;
    }
}
