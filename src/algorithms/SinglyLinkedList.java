package algorithms;


public class SinglyLinkedList {

    // Node class
    private static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;
    private int size;

    // Constructor
    public SinglyLinkedList() {
        head = null;
        size = 0;
    }

    // 1. Check empty
    public boolean isEmpty() {
        return head == null;
    }

    // 2. Get size
    public int size() {
        return size;
    }

    // 3. Add first
    public void addFirst(int data) {
        Node newNode = new Node(data);

        newNode.next = head;
        head = newNode;

        size++;
    }

    // 4. Add last
    public void addLast(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
        } else {
            Node current = head;

            while (current.next != null) {
                current = current.next;
            }

            current.next = newNode;
        }

        size++;
    }

    // 5. Add at index
    public void add(int index, int data) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException();
        }

        if (index == 0) {
            addFirst(data);
            return;
        }

        Node newNode = new Node(data);
        Node current = head;

        for (int i = 0; i < index - 1; i++) {
            current = current.next;
        }

        newNode.next = current.next;
        current.next = newNode;

        size++;
    }

    // 6. Remove first
    public int removeFirst() {
        if (isEmpty()) {
            throw new IllegalStateException("List is empty");
        }

        int removedData = head.data;
        head = head.next;

        size--;

        return removedData;
    }

    // 7. Remove last
    public int removeLast() {
        if (isEmpty()) {
            throw new IllegalStateException("List is empty");
        }

        if (head.next == null) {
            return removeFirst();
        }

        Node current = head;

        while (current.next.next != null) {
            current = current.next;
        }

        int removedData = current.next.data;
        current.next = null;

        size--;

        return removedData;
    }

    // 8. Remove at index
    public int remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }

        if (index == 0) {
            return removeFirst();
        }

        Node current = head;

        for (int i = 0; i < index - 1; i++) {
            current = current.next;
        }

        int removedData = current.next.data;
        current.next = current.next.next;

        size--;

        return removedData;
    }

    // 9. Get element at index
    public int get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }

        Node current = head;

        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        return current.data;
    }

    // 10. Search element
    public boolean contains(int data) {
        Node current = head;

        while (current != null) {
            if (current.data == data) {
                return true;
            }

            current = current.next;
        }

        return false;
    }

    // 11. Find index
    public int indexOf(int data) {
        Node current = head;
        int index = 0;

        while (current != null) {
            if (current.data == data) {
                return index;
            }

            current = current.next;
            index++;
        }

        return -1;
    }

    // 12. Print list
    public void display() {
        Node current = head;

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }

        System.out.println("null");
    }

    // 13. Clear list
    public void clear() {
        head = null;
        size = 0;
    }

    // Main method
    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();

        list.addFirst(10);
        list.addFirst(5);
        list.addLast(20);
        list.addLast(30);

        list.display();
        // 5 -> 10 -> 20 -> 30 -> null

        list.add(2, 15);
        list.display();
        // 5 -> 10 -> 15 -> 20 -> 30 -> null

        System.out.println("Size: " + list.size());
        System.out.println("Element at index 2: " + list.get(2));
        System.out.println("Contains 20: " + list.contains(20));

        list.remove(2);
        list.display();
        // 5 -> 10 -> 20 -> 30 -> null

        list.removeFirst();
        list.removeLast();
        list.display();
        // 10 -> 20 -> null
    }
}
