package dsa.datastructures.graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Graph {

    private final int vertexCount;
    private int edgeCount;
    private final List<List<Integer>> adjacency;

    public Graph(int vertexCount) {
        if (vertexCount < 0) {
            throw new IllegalArgumentException("Number of vertices cannot be negative.");
        }

        this.vertexCount = vertexCount;
        this.adjacency = new ArrayList<>();

        for (int i = 0; i < vertexCount; i++) {
            adjacency.add(new ArrayList<>());
        }
    }

    public int V() {
        return vertexCount;
    }

    public int E() {
        return edgeCount;
    }

    public void addEdge(int v, int w) {
        validateVertex(v);
        validateVertex(w);
        adjacency.get(v).add(w);
        adjacency.get(w).add(v);
        edgeCount++;
    }

    public List<Integer> adj(int v) {
        validateVertex(v);
        return Collections.unmodifiableList(adjacency.get(v));
    }

    public int degree(int v) {
        validateVertex(v);
        return adjacency.get(v).size();
    }

    public void bfs(int start) {
        validateVertex(start);

        boolean[] visited = new boolean[vertexCount];
        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        queue.offer(start);

        while (!queue.isEmpty()) {
            int u = queue.poll();
            System.out.print(u + " ");

            for (int v : adjacency.get(u)) {
                if (!visited[v]) {
                    visited[v] = true;
                    queue.offer(v);
                }
            }
        }
        System.out.println();
    }

    public void dfs(int start) {
        validateVertex(start);
        boolean[] visited = new boolean[vertexCount];
        dfs(start, visited);
        System.out.println();
    }

    private void dfs(int u, boolean[] visited) {
        visited[u] = true;
        System.out.print(u + " ");

        for (int v : adjacency.get(u)) {
            if (!visited[v]) {
                dfs(v, visited);
            }
        }
    }

    private void validateVertex(int v) {
        if (v < 0 || v >= vertexCount) {
            throw new IllegalArgumentException(
                "Vertex " + v + " is invalid. Valid range: 0 to " + (vertexCount - 1)
            );
        }
    }

    public static void main(String[] args) {
        Graph g = new Graph(7);

        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 3);
        g.addEdge(1, 4);
        g.addEdge(2, 5);
        g.addEdge(2, 6);

        System.out.print("BFS: ");
        g.bfs(0);

        System.out.print("DFS: ");
        g.dfs(0);
    }
}
