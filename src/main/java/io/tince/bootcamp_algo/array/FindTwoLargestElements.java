package io.tince.bootcamp_algo.array;

import java.util.Arrays;

/**
 * Find the Two Largest Element
 * <p>
 * Given an unsorted integer array "arr", find the two largest distinct elements in a single pass (without sorting the array)
 * Input: arr = [4, 2, 7, 1, 9, 3]
 * Output: [9, 7] (largest, second largest)
 */
public class FindTwoLargestElements {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(findTheTwoLargestElements(new int[]{4, 2, 7, 1, 9, 3})));
        System.out.println(Arrays.toString(findTheTwoLargestElements(new int[]{-5, -2, -8, -1})));
        System.out.println(Arrays.toString(findTheTwoLargestElements(new int[]{-10, 5, 3, -1, 8})));
        System.out.println(Arrays.toString(findTheTwoLargestElements(new int[]{5, 5, 3})));
        System.out.println(Arrays.toString(findTheTwoLargestElements(new int[]{7, 7, 7, 7})));
        System.out.println(Arrays.toString(findTheTwoLargestElements(new int[]{3, 9})));
        System.out.println(Arrays.toString(findTheTwoLargestElements(new int[]{100, 50, 20, 10})));
        System.out.println(Arrays.toString(findTheTwoLargestElements(new int[]{10, 20, 50, 100})));
        System.out.println(Arrays.toString(findTheTwoLargestElements(new int[]{50, 10, 100, 20})));
        System.out.println(Arrays.toString(findTheTwoLargestElements(new int[]{Integer.MIN_VALUE, -1, -2})));
    }

    public static int[] findTheTwoLargestElements(int[] elements) {
        if (elements == null || elements.length < 2) {
            throw new IllegalArgumentException("Should be minimum 2 elements");
        }
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 0; i < elements.length; i++) {
            if (elements[i] >= largest) {
                secondLargest = largest;
                largest = elements[i];
            } else if (elements[i] > secondLargest) {
                secondLargest = elements[i];
            }
        }
        return new int[]{largest, secondLargest};
    }
}
