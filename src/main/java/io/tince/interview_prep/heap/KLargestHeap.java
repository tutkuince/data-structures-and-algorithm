package io.tince.interview_prep.heap;

import java.util.Arrays;
import java.util.PriorityQueue;

/**
 * K Largest Elements. Given an unsorted integer array arr and an integer k, return the k largest elements. The order of the result does not matter. Duplicates count separately.
 * <p>
 * Implement it with a PriorityQueue (min-heap): add all elements, then remove the smallest n - k elements. Return what is left in the heap.
 * <p>
 * Throw IllegalArgumentException if arr is null or k is out of range (reuse validate).
 *
 */
public class KLargestHeap {
    static void main() {
        System.out.println(Arrays.toString(findKLargestWithPriorityQueueA(new int[]{3, 1, 5, 12, 2, 11}, 3)));
        System.out.println(Arrays.toString(findKLargestWithPriorityQueueA(new int[]{5, 5, 3}, 2)));
        System.out.println(Arrays.toString(findKLargestWithPriorityQueueA(new int[]{-5, -2, -8, -1}, 2)));
        System.out.println(Arrays.toString(findKLargestWithPriorityQueueA(new int[]{7}, 1)));
        System.out.println(Arrays.toString(findKLargestWithPriorityQueueA(new int[]{4, 2, 9}, 3)));
    }

    public static int[] findKLargestWithPriorityQueueBruteForce(int[] arr, int k) {
        validate(arr, k);
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
        int smallestValueCount = arr.length - k;
        int[] result = new int[k];
        int counter = 0;
        for (int i = 0; i < arr.length; i++) {
            priorityQueue.add(arr[i]);
        }
        for (int i = 0; i < smallestValueCount; i++) {
            priorityQueue.poll();
        }
        for (Integer value : priorityQueue) {
            result[counter] = value;
            counter++;
        }
        return result;
    }

    public static int[] findKLargestWithPriorityQueueA(int[] arr, int k) {
        validate(arr, k);
        int[] result = new int[k];
        int counter = 0;
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
        for (int i = 0; i < arr.length; i++) {
            priorityQueue.add(arr[i]);
            if (priorityQueue.size() > k) {
                priorityQueue.poll();
            }
        }
        for (Integer value : priorityQueue) {
            result[counter++] = value;
        }
        return result;
    }

    private static void validate(int[] arr, int k) {
        if (arr == null || k < 1 || k > arr.length) {
            throw new IllegalArgumentException();
        }
    }
}
