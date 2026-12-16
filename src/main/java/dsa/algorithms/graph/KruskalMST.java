package dsa.algorithms.graph;

import dsa.datastructures.unionfind.UnionFind;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class KruskalMST {

    static class Edge implements Comparable<Edge> {
        int source;
        int destination;
        int weight;

        Edge(int source, int destination, int weight) {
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

    public void addEdge(int source, int destination, int weight) {
        edges.add(new Edge(source, destination, weight));
    }

    public void findMST() {
        Collections.sort(edges);
        UnionFind uf = new UnionFind(vertices);

        List<Edge> mst = new ArrayList<>();
        int totalWeight = 0;

        for (Edge edge : edges) {
            if (uf.union(edge.source, edge.destination)) {
                mst.add(edge);
                totalWeight += edge.weight;

                if (mst.size() == vertices - 1) {
                    break;
                }
            }
        }
        printMST(mst, totalWeight);
    }

    private void printMST(List<Edge> mst, int totalWeight) {
        System.out.println("Minimum Spanning Tree (Kruskal):");

        for (Edge edge : mst) {
            System.out.println(edge.source + " -- " + edge.destination + " : " + edge.weight);
        }

        if (mst.size() != vertices - 1) {
            System.out.println("Graph is disconnected. Minimum Spanning Forest found.");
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
