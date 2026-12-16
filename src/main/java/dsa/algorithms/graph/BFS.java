package dsa.algorithms.graph;

import dsa.datastructures.graph.Digraph;

import java.util.ArrayDeque;
import java.util.Queue;

public class BFS {

    private final boolean[] visited;

    public BFS(Digraph graph) {
        visited = new boolean[graph.V()];
    }

    public void traverseFrom(Digraph graph, int start) {
        if (start < 0 || start >= graph.V()) {
            throw new IllegalArgumentException("Invalid start vertex: " + start);
        }

        Queue<Integer> queue = new ArrayDeque<>();
        visited[start] = true;
        queue.offer(start);

        while (!queue.isEmpty()) {
            int vertex = queue.poll();
            System.out.print(vertex + " ");

            for (int neighbor : graph.adj(vertex)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.offer(neighbor);
                }
            }
        }
        System.out.println();
    }

    public boolean isVisited(int vertex) {
        if (vertex < 0 || vertex >= visited.length) {
            throw new IllegalArgumentException("Invalid vertex: " + vertex);
        }
        return visited[vertex];
    }

    public static void main(String[] args) {
        Digraph graph = Digraph.createSampleDAG();
        BFS search = new BFS(graph);

        System.out.print("BFS starting at vertex 5: ");
        search.traverseFrom(graph, 5);
    }
}
