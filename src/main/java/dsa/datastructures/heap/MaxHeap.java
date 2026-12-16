package dsa.datastructures.heap;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class MaxHeap {

    private final List<Integer> heap;

    public MaxHeap() {
        heap = new ArrayList<>();
    }

    public MaxHeap(int[] arr) {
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

            if (heap.get(index) <= heap.get(parentIndex)) {
                break;
            }
            swap(index, parentIndex);
            index = parentIndex;
        }
    }

    public int extractMax() {
        if (isEmpty()) {
            throw new NoSuchElementException("Heap is empty");
        }

        int max = heap.get(0);

        if (heap.size() == 1) {
            heap.remove(0);
            return max;
        }

        swap(0, heap.size() - 1);
        heap.remove(heap.size() - 1);
        sink(0);
        return max;
    }

    private void sink(int index) {
        int n = heap.size();

        while (leftChild(index) < n) {
            int largestChild = leftChild(index);

            if (rightChild(index) < n && heap.get(rightChild(index)) > heap.get(leftChild(index))) {
                largestChild = rightChild(index);
            }

            if (heap.get(index) >= heap.get(largestChild)) {
                break;
            }
            swap(index, largestChild);
            index = largestChild;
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

    public void printDescending() {
        MaxHeap copy = new MaxHeap(toArray());

        while (!copy.isEmpty()) {
            System.out.print(copy.extractMax() + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        MaxHeap maxHeap = new MaxHeap();

        maxHeap.insert(10);
        maxHeap.insert(20);
        maxHeap.insert(5);
        maxHeap.insert(30);
        maxHeap.insert(15);

        System.out.println("MaxHeap:");
        maxHeap.display();

        System.out.println("Maximum: " + maxHeap.peek());
        System.out.println("Extract max: " + maxHeap.extractMax());

        System.out.println("Heap after extract:");
        maxHeap.display();

        System.out.println("Insert 40:");
        maxHeap.insert(40);
        maxHeap.display();

        System.out.println("Descending order:");
        maxHeap.printDescending();

        System.out.println("Build heap from array:");
        MaxHeap anotherHeap = new MaxHeap(new int[]{4, 10, 3, 5, 1, 15});
        anotherHeap.display();
    }
}
