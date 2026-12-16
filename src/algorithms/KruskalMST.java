import java.util.*;

public class KruskalMST {

    // Represents an undirected weighted edge
    static class Edge implements Comparable<Edge> {

        int source;
        int destination;
        int weight;

        public Edge(int source, int destination, int weight) {
            this.source = source;
            this.destination = destination;
            this.weight = weight;
        }

        @Override
        public int compareTo(Edge other) {
            return Integer.compare(this.weight, other.weight);
        }
    }

    private final int vertices;
    private final List<Edge> edges;

    public KruskalMST(int vertices) {
        this.vertices = vertices;
        this.edges = new ArrayList<>();
    }

    // Add an undirected weighted edge
    public void addEdge(int source, int destination, int weight) {
        edges.add(new Edge(source, destination, weight));
    }

    // Kruskal's algorithm
    public void findMST() {

        // Step 1: Sort edges by ascending weight
        Collections.sort(edges);

        // Step 2: Initialize Union-Find
        UnionFind uf = new UnionFind(vertices);

        List<Edge> mst = new ArrayList<>();
        int totalWeight = 0;

        // Step 3: Process edges in sorted order
        for (Edge edge : edges) {

            int u = edge.source;
            int v = edge.destination;

            // Include edge only if it does not create a cycle
            if (uf.union(u, v)) {

                mst.add(edge);
                totalWeight += edge.weight;

                // MST contains exactly V - 1 edges
                if (mst.size() == vertices - 1) {
                    break;
                }
            }
        }

        // Step 4: Print MST
        printMST(mst, totalWeight);
    }

    // Print Minimum Spanning Tree
    private void printMST(List<Edge> mst, int totalWeight) {

        System.out.println("Minimum Spanning Tree (Kruskal):");

        for (Edge edge : mst) {
            System.out.println(
                edge.source + " -- " +
                edge.destination + " : " +
                edge.weight
            );
        }

        if (mst.size() != vertices - 1) {
            System.out.println(
                "Graph is disconnected. Minimum Spanning Forest found."
            );
        }

        System.out.println("Total MST Weight: " + totalWeight);
    }

    public static void main(String[] args) {

        KruskalMST graph = new KruskalMST(6);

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
