package dsa.algorithms.graph;

import dsa.datastructures.graph.Digraph;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class TopologicalSortKahn {

    public static List<Integer> sort(Digraph graph) {
        int n = graph.V();
        int[] inDegree = new int[n];

        for (int v = 0; v < n; v++) {
            for (int neighbor : graph.adj(v)) {
                inDegree[neighbor]++;
            }
        }

        Queue<Integer> queue = new ArrayDeque<>();
        for (int v = 0; v < n; v++) {
            if (inDegree[v] == 0) {
                queue.offer(v);
            }
        }

        List<Integer> order = new ArrayList<>();

        while (!queue.isEmpty()) {
            int vertex = queue.poll();
            order.add(vertex);

            for (int neighbor : graph.adj(vertex)) {
                inDegree[neighbor]--;
                if (inDegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        if (order.size() != n) {
            throw new IllegalStateException("Graph contains a cycle; topological ordering does not exist.");
        }
        return order;
    }

    public static void main(String[] args) {
        Digraph graph = Digraph.createSampleDAG();

        System.out.println("Topological order (Kahn): " + sort(graph));

        System.out.println("\nTesting a cyclic graph:");
        try {
            System.out.println(sort(Digraph.createSampleCyclicGraph()));
        } catch (IllegalStateException exception) {
            System.out.println(exception.getMessage());
        }
    }
}
