package dsa.algorithms.graph;

import dsa.datastructures.graph.Digraph;

public class DFS {

    private final boolean[] visited;

    public DFS(Digraph graph) {
        visited = new boolean[graph.V()];
    }

    public void traverseFrom(Digraph graph, int start) {
        validateStart(graph, start);
        dfs(graph, start);
        System.out.println();
    }

    private void dfs(Digraph graph, int vertex) {
        visited[vertex] = true;
        System.out.print(vertex + " ");

        for (int neighbor : graph.adj(vertex)) {
            if (!visited[neighbor]) {
                dfs(graph, neighbor);
            }
        }
    }

    public boolean isVisited(int vertex) {
        if (vertex < 0 || vertex >= visited.length) {
            throw new IllegalArgumentException("Invalid vertex: " + vertex);
        }
        return visited[vertex];
    }

    private void validateStart(Digraph graph, int start) {
        if (start < 0 || start >= graph.V()) {
            throw new IllegalArgumentException("Invalid start vertex: " + start);
        }
    }

    public static void main(String[] args) {
        Digraph graph = Digraph.createSampleDAG();
        DFS search = new DFS(graph);

        System.out.print("DFS starting at vertex 5: ");
        search.traverseFrom(graph, 5);
    }
}
