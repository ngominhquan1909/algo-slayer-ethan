# Algo Slayer

Kho bài tập **Cấu trúc dữ liệu & Giải thuật (DSA)** bằng Java, được tổ chức lại theo
chuẩn thư mục Maven (`src/main/java/...`) để dễ học, dễ tra cứu và dễ mở rộng.

Mỗi class đều có một hàm `main` riêng để bạn có thể chạy và quan sát kết quả ngay,
không phụ thuộc framework test nào — chỉ cần JDK 17+.

## Cấu trúc thư mục

```
src/main/java/dsa/
├── datastructures/              # Cách cài đặt các cấu trúc dữ liệu từ đầu
│   ├── linkedlist/
│   │   ├── SinglyLinkedList.java
│   │   └── DoublyLinkedList.java
│   ├── stack/
│   │   └── LinkedStack.java
│   ├── queue/
│   │   └── LinkedQueue.java
│   ├── tree/
│   │   ├── BinarySearchTree.java
│   │   └── AVLTree.java
│   ├── heap/
│   │   ├── MinHeap.java
│   │   └── MaxHeap.java
│   ├── hashtable/
│   │   └── HashTable.java       # HashMap tự cài, separate chaining
│   ├── trie/
│   │   └── Trie.java
│   ├── graph/
│   │   ├── Graph.java           # Đồ thị vô hướng (adjacency list)
│   │   └── Digraph.java         # Đồ thị có hướng (adjacency list)
│   └── unionfind/
│       └── UnionFind.java       # Disjoint Set Union (path compression + rank)
│
├── algorithms/                  # Các thuật toán kinh điển, hoạt động trên dữ liệu thô
│   ├── sorting/
│   │   ├── BubbleSort.java
│   │   ├── SelectionSort.java
│   │   ├── InsertionSort.java
│   │   ├── MergeSort.java
│   │   ├── QuickSort.java
│   │   ├── QuickSortWithShuffle.java
│   │   └── HeapSort.java
│   ├── searching/
│   │   └── BinarySearch.java
│   ├── graph/
│   │   ├── BFS.java / DFS.java
│   │   ├── CycleDetection.java
│   │   ├── TopologicalSortDFS.java / TopologicalSortKahn.java
│   │   ├── Dijkstra.java / BellmanFord.java / DAGShortestPath.java
│   │   └── PrimMST.java / KruskalMST.java
│   ├── dp/                      # Quy hoạch động
│   │   ├── Fibonacci.java
│   │   ├── Knapsack01.java
│   │   ├── LongestCommonSubsequence.java
│   │   ├── LongestIncreasingSubsequence.java
│   │   └── CoinChange.java
│   └── backtracking/
│       ├── Permutations.java
│       ├── Subsets.java
│       └── NQueens.java
│
└── exercises/leetcode/          # Bài tập nền tảng kiểu LeetCode, theo chủ đề
    ├── arrays/
    │   ├── TwoSum.java
    │   ├── ThreeSum.java
    │   ├── SortedArraysIntersection.java
    │   ├── CountEqualPairs.java
    │   ├── MaxSubArray.java             # Kadane's Algorithm
    │   ├── ProductExceptSelf.java
    │   └── ContainerWithMostWater.java
    ├── strings/
    │   ├── ValidParentheses.java
    │   ├── ValidAnagram.java
    │   └── LongestSubstringWithoutRepeating.java
    ├── linkedlist/
    │   ├── ReverseLinkedList.java
    │   ├── LinkedListCycle.java         # Floyd's Cycle Detection
    │   └── MergeTwoSortedLists.java
    └── binarysearch/
        ├── SearchInsertPosition.java
        └── FirstAndLastPosition.java
```

## Lộ trình học đề xuất

1. **Cấu trúc dữ liệu nền tảng**: `SinglyLinkedList` → `DoublyLinkedList` → `LinkedStack` → `LinkedQueue`
2. **Cây & Heap**: `BinarySearchTree` → `AVLTree` → `MinHeap` / `MaxHeap`
3. **Bảng băm & Trie**: `HashTable` → `Trie`
4. **Sắp xếp** (từ đơn giản đến tối ưu): `SelectionSort` → `BubbleSort` → `InsertionSort` → `MergeSort` → `QuickSort` → `QuickSortWithShuffle` → `HeapSort`
5. **Tìm kiếm**: `BinarySearch`
6. **Đồ thị**: `Graph`/`Digraph` → `BFS`/`DFS` → `CycleDetection` → `TopologicalSortDFS`/`Kahn` → `UnionFind` → `KruskalMST`/`PrimMST` → `Dijkstra` → `BellmanFord`/`DAGShortestPath`
7. **Quy hoạch động**: `Fibonacci` → `Knapsack01` → `LongestCommonSubsequence` → `LongestIncreasingSubsequence` → `CoinChange`
8. **Quay lui (Backtracking)**: `Subsets` → `Permutations` → `NQueens`
9. **Luyện tập kiểu LeetCode**: đi lần lượt theo từng thư mục trong `exercises/leetcode`, bắt đầu từ `arrays` rồi đến `strings`, `linkedlist`, `binarysearch`.

## Cách build & chạy

Yêu cầu JDK 17 trở lên.

```bash
# Biên dịch toàn bộ project
mkdir -p out
javac -d out $(find src -name "*.java")

# Chạy một class bất kỳ, ví dụ:
java -cp out dsa.algorithms.sorting.QuickSort
java -cp out dsa.algorithms.graph.Dijkstra
java -cp out dsa.exercises.leetcode.arrays.TwoSum
```

Hoặc build bằng Maven (nếu đã cài `mvn`):

```bash
mvn compile
mvn exec:java -Dexec.mainClass="dsa.algorithms.sorting.QuickSort"
```

## Quy ước

- Mỗi class tập trung vào **một** cấu trúc dữ liệu hoặc **một** thuật toán duy nhất (Single Responsibility).
- Tên package phản ánh đúng vị trí thư mục, không còn tình trạng thiếu `package` hoặc sai gói như bản cũ.
- Code không chứa comment — tên biến/phương thức được đặt rõ nghĩa để tự giải thích; phần giải thích thuật toán nằm ở README này và tên class/method.
- Mỗi file có `main` để chạy thử nhanh, không cần thiết lập test framework.
