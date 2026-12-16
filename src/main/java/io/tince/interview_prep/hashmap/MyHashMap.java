package io.tince.interview_prep.hashmap;


public class MyHashMap {
    static void main() {
        MyHashMap myHashMap = new MyHashMap();
        myHashMap.put(null, "x");

    }

    private Node[] nodes;

    public MyHashMap() {
        nodes = new Node[16];
    }

    private int indexFor(String key) {
        return Math.floorMod(key.hashCode(), nodes.length);
    }

    public String get(String key) {
        int index = indexFor(key);
        Node node = nodes[index];
        while (node != null) {
            if (node.key.equals(key)) return node.value;
            node = node.next;
        }
        return null;
    }

    public void put(String key, String value) {
        int index = indexFor(key);
        if (nodes[index] == null) {
            nodes[index] = new Node(key, value);
        } else {
            Node current = nodes[index];
            while (true) {
                if (current.key.equals(key)) {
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

    static class Node {
        private String key;
        private String value;
        private Node next;

        public Node(String key, String value) {
            this.key = key;
            this.value = value;
        }
    }
}
