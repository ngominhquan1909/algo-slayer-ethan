import java.util.*;

public class PrimMST {

    // Represents a weighted edge
    static class Edge {

        int destination;
        int weight;

        public Edge(int destination, int weight) {
            this.destination = destination;
            this.weight = weight;
        }
    }

    // Represents a candidate edge in PriorityQueue
    static class Node {

        int vertex;
        int parent;
        int weight;

        public Node(int vertex, int parent, int weight) {
            this.vertex = vertex;
            this.parent = parent;
            this.weight = weight;
        }
    }

    private final int vertices;
    private final List<List<Edge>> adjacencyList;

    public PrimMST(int vertices) {

        this.vertices = vertices;
        this.adjacencyList = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            adjacencyList.add(new ArrayList<>());
        }
    }

    // Add an undirected weighted edge
    public void addEdge(int source, int destination, int weight) {

        adjacencyList.get(source).add(
            new Edge(destination, weight)
        );

        adjacencyList.get(destination).add(
            new Edge(source, weight)
        );
    }

    // Prim's algorithm
    public void findMST() {

        boolean[] visited = new boolean[vertices];

        PriorityQueue<Node> pq = new PriorityQueue<>(
            Comparator.comparingInt(node -> node.weight)
        );

        List<Node> mst = new ArrayList<>();

        int totalWeight = 0;

        // Step 1: Start from vertex 0
        pq.offer(new Node(0, -1, 0));

        // Step 2: Process candidate edges
        while (!pq.isEmpty()) {

            Node current = pq.poll();

            int u = current.vertex;

            // Skip already visited vertices
            if (visited[u]) {
                continue;
            }

            // Add vertex to MST
            visited[u] = true;

            // Store selected edge
            if (current.parent != -1) {
                mst.add(current);
                totalWeight += current.weight;
            }

            // Step 3: Add adjacent edges to PriorityQueue
            for (Edge edge : adjacencyList.get(u)) {

                int v = edge.destination;

                if (!visited[v]) {

                    pq.offer(
                        new Node(v, u, edge.weight)
                    );
                }
            }
        }

        // Step 4: Print MST
        printMST(mst, totalWeight);
    }

    // Print Minimum Spanning Tree
    private void printMST(List<Node> mst, int totalWeight) {

        System.out.println("Minimum Spanning Tree (Prim):");

        for (Node node : mst) {

            System.out.println(
                node.parent + " -- " +
                node.vertex + " : " +
                node.weight
            );
        }

        if (mst.size() != vertices - 1) {
            System.out.println(
                "Graph is disconnected. " +
                "Minimum Spanning Forest not fully constructed."
            );
        }

        System.out.println("Total MST Weight: " + totalWeight);
    }

    public static void main(String[] args) {

        PrimMST graph = new PrimMST(6);

        graph.addEdge(0, 1, 4);
        graph.addEdge(0, 2, 4);
        graph.addEdge(1, 2, 2);
        graph.addEdge(1, 3, 5);
        graph.addEdge(2, 3, 5);
        graph.addEdge(2, 4, 11);
        graph.addEdge(3, 4, 2);
        graph.addEdge(3, 5, 6);
        graph.addEdge(4, 5, 1);

        graph.findMST();
    }
}
