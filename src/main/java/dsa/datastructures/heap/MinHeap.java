package dsa.datastructures.heap;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class MinHeap {

    private final List<Integer> heap;

    public MinHeap() {
        heap = new ArrayList<>();
    }

    public MinHeap(int[] arr) {
        heap = new ArrayList<>();

        for (int value : arr) {
            heap.add(value);
        }

        for (int i = parent(heap.size() - 1); i >= 0; i--) {
            sink(i);
        }
    }

    private int parent(int index) {
        return (index - 1) / 2;
    }

    private int leftChild(int index) {
        return 2 * index + 1;
    }

    private int rightChild(int index) {
        return 2 * index + 2;
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public int size() {
        return heap.size();
    }

    public int peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Heap is empty");
        }
        return heap.get(0);
    }

    public void insert(int value) {
        heap.add(value);
        swim(heap.size() - 1);
    }

    private void swim(int index) {
        while (index > 0) {
            int parentIndex = parent(index);

            if (heap.get(index) >= heap.get(parentIndex)) {
                break;
            }
            swap(index, parentIndex);
            index = parentIndex;
        }
    }

    public int extractMin() {
        if (isEmpty()) {
            throw new NoSuchElementException("Heap is empty");
        }

        int min = heap.get(0);

        if (heap.size() == 1) {
            heap.remove(0);
            return min;
        }

        swap(0, heap.size() - 1);
        heap.remove(heap.size() - 1);
        sink(0);
        return min;
    }

    private void sink(int index) {
        int n = heap.size();

        while (leftChild(index) < n) {
            int smallestChild = leftChild(index);

            if (rightChild(index) < n && heap.get(rightChild(index)) < heap.get(leftChild(index))) {
                smallestChild = rightChild(index);
            }

            if (heap.get(index) <= heap.get(smallestChild)) {
                break;
            }
            swap(index, smallestChild);
            index = smallestChild;
        }
    }

    private void swap(int i, int j) {
        int temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    public void display() {
        System.out.println(heap);
    }

    public int[] toArray() {
        int[] result = new int[heap.size()];
        for (int i = 0; i < heap.size(); i++) {
            result[i] = heap.get(i);
        }
        return result;
    }

    public void printAscending() {
        MinHeap copy = new MinHeap(toArray());

        while (!copy.isEmpty()) {
            System.out.print(copy.extractMin() + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        MinHeap minHeap = new MinHeap();

        minHeap.insert(10);
        minHeap.insert(20);
        minHeap.insert(5);
        minHeap.insert(30);
        minHeap.insert(15);

        System.out.println("MinHeap:");
        minHeap.display();

        System.out.println("Minimum: " + minHeap.peek());
        System.out.println("Extract min: " + minHeap.extractMin());

        System.out.println("Heap after extract:");
        minHeap.display();

        System.out.println("Insert 2:");
        minHeap.insert(2);
        minHeap.display();

        System.out.println("Ascending order:");
        minHeap.printAscending();

        System.out.println("Build heap from array:");
        MinHeap anotherHeap = new MinHeap(new int[]{4, 10, 3, 5, 1, 15});
        anotherHeap.display();
    }
}
