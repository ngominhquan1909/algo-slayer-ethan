package algorithms;
import java.util.*;

public class Graph {

    private int V;
    private ArrayList<Integer>[] adj;

    @SuppressWarnings("unchecked")
    public Graph(int V) {
        this.V = V;
        adj = new ArrayList[V];

        for (int i = 0; i < V; i++) {
            adj[i] = new ArrayList<>();
        }
    }

    // Add undirected edge
    public void addEdge(int u, int v) {
        adj[u].add(v);
        adj[v].add(u);
    }

    // BFS - Breadth First Search
    public void BFS(int start) {
        boolean[] visited = new boolean[V];
        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        queue.offer(start);

        while (!queue.isEmpty()) {
            int u = queue.poll();

            System.out.print(u + " ");

            for (int v : adj[u]) {
                if (!visited[v]) {
                    visited[v] = true;
                    queue.offer(v);
                }
            }
        }
    }

    // DFS - Recursive
    public void DFS(int start) {
        boolean[] visited = new boolean[V];
        DFSRecursive(start, visited);
    }

    private void DFSRecursive(int u, boolean[] visited) {
        visited[u] = true;
        System.out.print(u + " ");

        for (int v : adj[u]) {
            if (!visited[v]) {
                DFSRecursive(v, visited);
            }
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
        g.BFS(0);

        System.out.println();

        System.out.print("DFS: ");
        g.DFS(0);
    }
}
