package io.tince.interview_prep.hashmap.leetcode;

/**
 * Design a HashMap without using any built-in hash table libraries.
 * <p>
 * Implement the MyHashMap class:
 * <p>
 * MyHashMap() initializes the object with an empty map.
 * void put(int key, int value) inserts a (key, value) pair into the HashMap. If the key already exists in the map, update the corresponding value.
 * int get(int key) returns the value to which the specified key is mapped, or -1 if this map contains no mapping for the key.
 * void remove(key) removes the key and its corresponding value if the map contains the mapping for the key.
 */
public class MyHashMap {
    private Node[] nodes;
    public MyHashMap() {
        nodes = new Node[10007];
    }

    public void put(int key, int value) {
        int index = indexOf(key);

        if(nodes[index] == null) {
            Node node = new Node(key, value);
            nodes[index] = node;
        } else {
            Node current = nodes[index];
            while (true) {
                if (current.key == key) {
                    current.value = value;
                    return;
                }
                if (current.next == null) {
                    current.next = new Node(key, value);
                    return;
                }
                current = current.next;
            }
        }
    }

    public int get(int key) {
        int index = indexOf(key);
        Node current = nodes[index];
        while (current != null) {
            if (current.key == key) {
                return current.value;
            }
            current = current.next;
        }
        return -1;
    }

    public void remove(int key) {
        int index = indexOf(key);
        Node current = nodes[index];
        Node previous = null;
        while (current != null) {
            if (current.key == key) {
                if (previous == null) {
                    nodes[index] = current.next;
                } else {
                    previous.next = current.next;
                }
                return;
            }
            previous = current;
            current = current.next;
        }
    }

    private int indexOf(int key) {
        return Math.floorMod(key, nodes.length);
    }

    public static class Node {
        int key;
        int value;
        Node next;

        public Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }
}
