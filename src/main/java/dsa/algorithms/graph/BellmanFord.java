package dsa.algorithms.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BellmanFord {

    private static final int INF = Integer.MAX_VALUE;

    static class Edge {
        int source;
        int destination;
        int weight;

        Edge(int source, int destination, int weight) {
            this.source = source;
            this.destination = destination;
            this.weight = weight;
        }
    }

    private final int vertices;
    private final List<Edge> edges;

    public BellmanFord(int vertices) {
        this.vertices = vertices;
        this.edges = new ArrayList<>();
    }

    public void addEdge(int source, int destination, int weight) {
        edges.add(new Edge(source, destination, weight));
    }

    public void shortestPath(int startVertex) {
        int[] distance = new int[vertices];
        Arrays.fill(distance, INF);
        distance[startVertex] = 0;

        for (int i = 1; i < vertices; i++) {
            boolean updated = false;

            for (Edge edge : edges) {
                int u = edge.source;
                int v = edge.destination;
                int weight = edge.weight;

                if (distance[u] != INF && distance[u] + weight < distance[v]) {
                    distance[v] = distance[u] + weight;
                    updated = true;
                }
            }

            if (!updated) {
                break;
            }
        }

        for (Edge edge : edges) {
            int u = edge.source;
            int v = edge.destination;
            int weight = edge.weight;

            if (distance[u] != INF && distance[u] + weight < distance[v]) {
                System.out.println("Graph contains a negative-weight cycle.");
                return;
            }
        }
        printDistances(distance, startVertex);
    }

    private void printDistances(int[] distance, int startVertex) {
        System.out.println("Shortest distances from vertex " + startVertex + ":");

        for (int i = 0; i < vertices; i++) {
            if (distance[i] == INF) {
                System.out.println("Vertex " + i + ": INF (Unreachable)");
            } else {
                System.out.println("Vertex " + i + ": " + distance[i]);
            }
        }
    }

    public static void main(String[] args) {
        BellmanFord graph = new BellmanFord(5);

        graph.addEdge(0, 1, -1);
        graph.addEdge(0, 2, 4);
        graph.addEdge(1, 2, 3);
        graph.addEdge(1, 3, 2);
        graph.addEdge(1, 4, 2);
        graph.addEdge(3, 2, 5);
        graph.addEdge(3, 1, 1);
        graph.addEdge(4, 3, -3);

        graph.shortestPath(0);
    }
}
