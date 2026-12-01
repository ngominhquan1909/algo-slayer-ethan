package algorithms;

public class HashTable<K, V> {

    // ==============================
    // 1. Node
    // ==============================

    private static class Node<K, V> {

        K key;
        V value;
        Node<K, V> next;

        Node(K key, V value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    // ==============================
    // 2. Fields
    // ==============================

    private Node<K, V>[] table;

    private int capacity;
    private int size;

    private static final int DEFAULT_CAPACITY = 16;
    private static final double LOAD_FACTOR = 0.75;

    // ==============================
    // 3. Constructor
    // ==============================

    public HashTable() {
        this.capacity = DEFAULT_CAPACITY;
        this.size = 0;
        this.table = createTable(capacity);
    }

    @SuppressWarnings("unchecked")
    private Node<K, V>[] createTable(int capacity) {
        return (Node<K, V>[]) new Node[capacity];
    }

    // ==============================
    // 4. Hash Function
    // ==============================

    private int hash(K key) {
        return Math.floorMod(key.hashCode(), capacity);
    }

    // ==============================
    // 5. PUT
    // ==============================

    public void put(K key, V value) {

        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }

        int index = hash(key);

        Node<K, V> current = table[index];

        // Update existing key
        while (current != null) {

            if (current.key.equals(key)) {
                current.value = value;
                return;
            }

            current = current.next;
        }

        // Insert new node at head
        Node<K, V> newNode = new Node<>(key, value);

        newNode.next = table[index];
        table[index] = newNode;

        size++;

        // Resize if necessary
        if ((double) size / capacity > LOAD_FACTOR) {
            resize();
        }
    }

    // ==============================
    // 6. GET
    // ==============================

    public V get(K key) {

        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }

        int index = hash(key);

        Node<K, V> current = table[index];

        while (current != null) {

            if (current.key.equals(key)) {
                return current.value;
            }

            current = current.next;
        }

        return null;
    }

    // ==============================
    // 7. REMOVE
    // ==============================

    public V remove(K key) {

        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }

        int index = hash(key);

        Node<K, V> current = table[index];
        Node<K, V> previous = null;

        while (current != null) {

            if (current.key.equals(key)) {

                if (previous == null) {
                    table[index] = current.next;
                } else {
                    previous.next = current.next;
                }

                size--;

                return current.value;
            }

            previous = current;
            current = current.next;
        }

        return null;
    }

    // ==============================
    // 8. CONTAINS KEY
    // ==============================

    public boolean containsKey(K key) {

        if (key == null) {
            return false;
        }

        int index = hash(key);

        Node<K, V> current = table[index];

        while (current != null) {

            if (current.key.equals(key)) {
                return true;
            }

            current = current.next;
        }

        return false;
    }

    // ==============================
    // 9. RESIZE & REHASH
    // ==============================

    private void resize() {

        Node<K, V>[] oldTable = table;

        capacity *= 2;

        table = createTable(capacity);

        for (int i = 0; i < oldTable.length; i++) {

            Node<K, V> current = oldTable[i];

            while (current != null) {

                Node<K, V> next = current.next;

                int newIndex = hash(current.key);

                current.next = table[newIndex];

                table[newIndex] = current;

                current = next;
            }
        }
    }

    // ==============================
    // 10. SIZE
    // ==============================

    public int size() {
        return size;
    }

    // ==============================
    // 11. IS EMPTY
    // ==============================

    public boolean isEmpty() {
        return size == 0;
    }

    // ==============================
    // 12. CLEAR
    // ==============================

    public void clear() {
        table = createTable(capacity);
        size = 0;
    }

    // ==============================
    // 13. CAPACITY
    // ==============================

    public int capacity() {
        return capacity;
    }

    // ==============================
    // 14. DISPLAY
    // ==============================

    public void display() {

        for (int i = 0; i < capacity; i++) {

            System.out.print("Bucket " + i + ": ");

            Node<K, V> current = table[i];

            while (current != null) {

                System.out.print(
                        "[" + current.key + " = "
                                + current.value + "] -> "
                );

                current = current.next;
            }

            System.out.println("null");
        }
    }
}
