package io.tince.interview_prep.hashmap;


public class MyHashMap {
    static void main() {
        MyHashMap m = new MyHashMap();
        for (int i = 0; i < 20; i++) m.put("k" + i, "v" + i);
        for (int i = 0; i < 20; i++) System.out.println(m.get("k" + i));
    }

    private Node[] nodes;
    private int size;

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

    private void resize() {
        Node[] oldNodes = nodes;
        nodes = new Node[oldNodes.length * 2];
        for (int i = 0; i < oldNodes.length; i++) {
            Node current = oldNodes[i];
            while (current != null) {
                Node next = current.next;
                int newIndex = indexFor(current.key);
                current.next = nodes[newIndex];
                nodes[newIndex] = current;
                current = next;
            }
        }
    }

    public void put(String key, String value) {
        if (size > nodes.length * 0.75) {
            resize();
        }
        int index = indexFor(key);
        if (nodes[index] == null) {
            nodes[index] = new Node(key, value);
            this.size++;
        } else {
            Node current = nodes[index];
            while (true) {
                if (current.key.equals(key)) {
                    current.value = value;
                    return;
                }
                if (current.next == null) {
                    current.next = new Node(key, value);
                    this.size++;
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
