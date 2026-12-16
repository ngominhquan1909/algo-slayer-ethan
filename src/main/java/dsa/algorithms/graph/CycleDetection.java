package dsa.algorithms.graph;

import dsa.datastructures.graph.Digraph;

public class CycleDetection {

    private final boolean[] visited;
    private final boolean[] onPath;
    private boolean hasCycle;

    public CycleDetection(Digraph graph) {
        int n = graph.V();
        visited = new boolean[n];
        onPath = new boolean[n];

        for (int v = 0; v < n; v++) {
            if (!visited[v]) {
                dfs(graph, v);
            }
        }
    }

    private void dfs(Digraph graph, int vertex) {
        visited[vertex] = true;
        onPath[vertex] = true;

        for (int neighbor : graph.adj(vertex)) {
            if (hasCycle) {
                break;
            }

            if (!visited[neighbor]) {
                dfs(graph, neighbor);
            } else if (onPath[neighbor]) {
                hasCycle = true;
                break;
            }
        }
        onPath[vertex] = false;
    }

    public boolean hasCycle() {
        return hasCycle;
    }

    public static void main(String[] args) {
        Digraph dag = Digraph.createSampleDAG();
        Digraph cyclic = Digraph.createSampleCyclicGraph();

        System.out.println("Sample DAG contains cycle: " + new CycleDetection(dag).hasCycle());
        System.out.println("Sample cyclic graph contains cycle: " + new CycleDetection(cyclic).hasCycle());
    }
}
