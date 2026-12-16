package dsa.algorithms.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class Dijkstra {

    private static final int INF = Integer.MAX_VALUE;

    static class Edge {
        int destination;
        int weight;

        Edge(int destination, int weight) {
            this.destination = destination;
            this.weight = weight;
        }
    }

    static class Node {
        int vertex;
        int distance;

        Node(int vertex, int distance) {
            this.vertex = vertex;
            this.distance = distance;
        }
    }

    private final int vertices;
    private final List<List<Edge>> adjacencyList;

    public Dijkstra(int vertices) {
        this.vertices = vertices;
        this.adjacencyList = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            adjacencyList.add(new ArrayList<>());
        }
    }

    public void addEdge(int source, int destination, int weight) {
        if (weight < 0) {
            throw new IllegalArgumentException("Dijkstra does not support negative edge weights.");
        }
        adjacencyList.get(source).add(new Edge(destination, weight));
    }

    public void shortestPath(int startVertex) {
        int[] distance = new int[vertices];
        boolean[] visited = new boolean[vertices];

        Arrays.fill(distance, INF);
        distance[startVertex] = 0;

        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingInt(node -> node.distance));
        pq.offer(new Node(startVertex, 0));

        while (!pq.isEmpty()) {
            Node current = pq.poll();
            int u = current.vertex;

            if (visited[u]) {
                continue;
            }
            visited[u] = true;

            for (Edge edge : adjacencyList.get(u)) {
                int v = edge.destination;
                int weight = edge.weight;

                if (!visited[v] && distance[u] + weight < distance[v]) {
                    distance[v] = distance[u] + weight;
                    pq.offer(new Node(v, distance[v]));
                }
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
        Dijkstra graph = new Dijkstra(6);

        graph.addEdge(0, 1, 4);
        graph.addEdge(0, 2, 2);
        graph.addEdge(1, 2, 5);
        graph.addEdge(1, 3, 10);
        graph.addEdge(2, 4, 3);
        graph.addEdge(4, 3, 4);
        graph.addEdge(3, 5, 11);
        graph.addEdge(4, 5, 2);

        graph.shortestPath(0);
    }
}
