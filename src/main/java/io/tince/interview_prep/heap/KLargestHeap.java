package io.tince.interview_prep.heap;

import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.stream.IntStream;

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
        System.out.println(Arrays.toString(findKLargestWithPriorityQueueBruteForceWithStream(new int[]{3, 1, 5, 12, 2, 11}, 3)));
        System.out.println(Arrays.toString(findKLargestWithPriorityQueueB(new int[]{5, 5, 3}, 2)));
        System.out.println(Arrays.toString(findKLargestWithPriorityQueueB(new int[]{-5, -2, -8, -1}, 2)));
        System.out.println(Arrays.toString(findKLargestWithPriorityQueueB(new int[]{7}, 1)));
        System.out.println(Arrays.toString(findKLargestWithPriorityQueueB(new int[]{4, 2, 9}, 3)));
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

    public static int[] findKLargestWithPriorityQueueBruteForceWithStream(int[] arr, int k) {
        validate(arr, k);
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
        int smallestValueCount = arr.length - k;
        Arrays.stream(arr).forEach(priorityQueue::add);
        IntStream.range(0, smallestValueCount).forEach(t -> priorityQueue.poll());
        return priorityQueue.stream().mapToInt(Integer::intValue).toArray();
    }

    public static int[] findKLargestWithPriorityQueueA(int[] arr, int k) {
        validate(arr, k);
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
        for (int i = 0; i < arr.length; i++) {
            priorityQueue.add(arr[i]);
            if (priorityQueue.size() > k) {
                priorityQueue.poll();
            }
        }
        return heapToArray(priorityQueue, k);
    }

    public static int[] findKLargestWithPriorityQueueAWithStream(int[] arr, int k) {
        validate(arr, k);
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
        Arrays.stream(arr).forEach(number -> {
            priorityQueue.add(number);
            if (priorityQueue.size() > k) {
                priorityQueue.poll();
            }
        });
        return heapToArrayWithStream(priorityQueue);
    }

    public static int[] findKLargestWithPriorityQueueB(int[] arr, int k) {
        validate(arr, k);
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
        for (int i = 0; i < arr.length; i++) {
            if (i < k) {
                priorityQueue.add(arr[i]);
            } else if (priorityQueue.peek() < arr[i]) {
                priorityQueue.poll();
                priorityQueue.add(arr[i]);
            }
        }
        return heapToArrayWithStream(priorityQueue);
    }

    public static int[] findKLargestWithPriorityQueueBWithStream(int[] arr, int k) {
        validate(arr, k);
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
        IntStream.range(0, arr.length).forEach(i -> {
            if (i < k) {
                priorityQueue.add(arr[i]);
            } else if (priorityQueue.peek() < arr[i]) {
                priorityQueue.poll();
                priorityQueue.add(arr[i]);
            }
        });
        return heapToArrayWithStream(priorityQueue);
    }

    private static int[] heapToArray(PriorityQueue<Integer> priorityQueue, int k) {
        int[] result = new int[k];
        int counter = 0;
        for (Integer value : priorityQueue) {
            result[counter++] = value;
        }
        return result;
    }

    private static int[] heapToArrayWithStream(PriorityQueue<Integer> priorityQueue) {
        return priorityQueue.stream().mapToInt(Integer::intValue).toArray();
    }

    private static void validate(int[] arr, int k) {
        if (arr == null || k < 1 || k > arr.length) {
            throw new IllegalArgumentException();
        }
    }
}
