package io.tince.interview_prep.heap;

import java.util.Arrays;

/**
 * K-Largest
 *
 * Given an unsorted integer array arr and an integer k,
 * return the k largest elements. The order does not matter.
 *
 * arr = [3, 1, 5, 12, 2, 11], k = 3  ->  [5, 12, 11]  (unsorted)
 *
 * */
public class KLargest {
    static void main() {
        System.out.println(Arrays.toString(findKLargestWithLoop(new int[]{3, 1, 5, 12, 2, 11}, 3)));    // [5, 11, 12] ya da herhangi sırada 5, 11, 12
        System.out.println(Arrays.toString(findKLargestWithLoop(new int[]{5, 5, 3}, 2)));               // [5, 5]
        System.out.println(Arrays.toString(findKLargestWithLoop(new int[]{-5, -2, -8, -1}, 2)));        // -1 ve -2
        System.out.println(Arrays.toString(findKLargestWithLoop(new int[]{7}, 1)));                     // [7]
        System.out.println(Arrays.toString(findKLargestWithLoop(new int[]{4, 2, 9}, 3)));               // üçü de
        try {
            System.out.println(Arrays.toString(findKLargest(new int[]{1, 2}, 0)));
        } catch (IllegalArgumentException e) {
            System.out.println("Expected error: invalid k");
        }

        try {
            System.out.println(Arrays.toString(findKLargest(null, 1)));
        } catch (IllegalArgumentException e) {
            System.out.println("Expected error: invalid array");
        }
    }

    public static int[] findKLargest(int[] arr, int k) {
        validate(arr, k);
        int[] copiedOf = Arrays.copyOf(arr, arr.length);
        Arrays.sort(copiedOf);
        return Arrays.copyOfRange(copiedOf, copiedOf.length - k, copiedOf.length);
    }

    public static int[] findKLargestWithLoop(int[] arr, int k) {
        validate(arr, k);
        int[] copiedOf = Arrays.copyOf(arr, arr.length);
        int[] result = new int[k];
        int counter = 0;
        Arrays.sort(copiedOf);
        for (int i = copiedOf.length - k; i < copiedOf.length; i++) {
            result[counter] = copiedOf[i];
            counter++;
        }
        return result;
    }

    public static int[] findKLargestWithStream(int[] arr, int k) {
        validate(arr, k);
        return Arrays.stream(arr).sorted().skip(arr.length - k).toArray();
    }

    private static void validate(int[] arr, int k) {
        if (arr == null || k < 1 || k > arr.length) {
            throw new IllegalArgumentException();
        }
    }
}