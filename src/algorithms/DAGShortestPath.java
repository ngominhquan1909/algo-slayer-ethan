import java.util.*;

public class DAGShortestPath {

    private static final int INF = Integer.MAX_VALUE;

    // Represents a directed weighted edge
    static class Edge {
        int destination;
        int weight;

        public Edge(int destination, int weight) {
            this.destination = destination;
            this.weight = weight;
        }
    }

    private final int vertices;
    private final List<List<Edge>> adjacencyList;

    public DAGShortestPath(int vertices) {
        this.vertices = vertices;
        this.adjacencyList = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            adjacencyList.add(new ArrayList<>());
        }
    }

    // Add a directed weighted edge
    public void addEdge(int source, int destination, int weight) {
        adjacencyList.get(source).add(
            new Edge(destination, weight)
        );
    }

    // Perform DFS to generate topological ordering
    private void topologicalSortUtil(
        int vertex,
        boolean[] visited,
        Stack<Integer> stack
    ) {
        visited[vertex] = true;

        for (Edge edge : adjacencyList.get(vertex)) {

            int neighbor = edge.destination;

            if (!visited[neighbor]) {
                topologicalSortUtil(neighbor, visited, stack);
            }
        }

        stack.push(vertex);
    }

    // Get topological ordering
    private Stack<Integer> topologicalSort() {

        boolean[] visited = new boolean[vertices];
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < vertices; i++) {

            if (!visited[i]) {
                topologicalSortUtil(i, visited, stack);
            }
        }

        return stack;
    }

    // DAG Shortest Path Algorithm
    public void shortestPath(int startVertex) {

        Stack<Integer> stack = topologicalSort();

        int[] distance = new int[vertices];

        // Step 1: Initialize distances
        Arrays.fill(distance, INF);
        distance[startVertex] = 0;

        // Step 2: Process vertices in topological order
        while (!stack.isEmpty()) {

            int u = stack.pop();

            if (distance[u] != INF) {

                for (Edge edge : adjacencyList.get(u)) {

                    int v = edge.destination;
                    int weight = edge.weight;

                    // Step 3: Relaxation
                    if (distance[u] + weight < distance[v]) {
                        distance[v] = distance[u] + weight;
                    }
                }
            }
        }

        // Step 4: Print shortest distances
        printDistances(distance, startVertex);
    }

    // Print shortest distances
    private void printDistances(int[] distance, int startVertex) {

        System.out.println(
            "Shortest distances from vertex " + startVertex + ":"
        );

        for (int i = 0; i < vertices; i++) {

            if (distance[i] == INF) {
                System.out.println("Vertex " + i + ": INF (Unreachable)");
            } else {
                System.out.println(
                    "Vertex " + i + ": " + distance[i]
                );
            }
        }
    }

    // Main method
    public static void main(String[] args) {

        DAGShortestPath graph = new DAGShortestPath(6);

        graph.addEdge(0, 1, 5);
        graph.addEdge(0, 2, 3);
        graph.addEdge(1, 3, 6);
        graph.addEdge(1, 2, 2);
        graph.addEdge(2, 4, 4);
        graph.addEdge(2, 5, 2);
        graph.addEdge(2, 3, 7);
        graph.addEdge(3, 4, -1);
        graph.addEdge(4, 5, -2);

        graph.shortestPath(1);
    }
}
