import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Directed graph implementation using an adjacency list.
 * Vertices are numbered from 0 to V - 1.
 */
public class Digraph {
    private final int vertexCount;
    private int edgeCount;
    private final List<List<Integer>> adjacency;

    public Digraph(int vertexCount) {
        if (vertexCount < 0) {
            throw new IllegalArgumentException("Number of vertices cannot be negative.");
        }

        this.vertexCount = vertexCount;
        this.edgeCount = 0;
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

    /** Adds the directed edge v -> w. Parallel edges are allowed. */
    public void addEdge(int v, int w) {
        validateVertex(v);
        validateVertex(w);
        adjacency.get(v).add(w);
        edgeCount++;
    }

    /** Removes one occurrence of the directed edge v -> w, if present. */
    public boolean removeEdge(int v, int w) {
        validateVertex(v);
        validateVertex(w);

        boolean removed = adjacency.get(v).remove(Integer.valueOf(w));
        if (removed) {
            edgeCount--;
        }
        return removed;
    }

    public List<Integer> adj(int v) {
        validateVertex(v);
        return Collections.unmodifiableList(adjacency.get(v));
    }

    public int outDegree(int v) {
        validateVertex(v);
        return adjacency.get(v).size();
    }

    public int inDegree(int v) {
        validateVertex(v);
        int count = 0;

        for (int from = 0; from < vertexCount; from++) {
            for (int to : adjacency.get(from)) {
                if (to == v) {
                    count++;
                }
            }
        }
        return count;
    }

    /** Returns a new graph in which every edge v -> w becomes w -> v. */
    public Digraph reverse() {
        Digraph reversed = new Digraph(vertexCount);

        for (int v = 0; v < vertexCount; v++) {
            for (int w : adjacency.get(v)) {
                reversed.addEdge(w, v);
            }
        }
        return reversed;
    }

    public void printGraph() {
        System.out.println("Directed graph:");
        for (int v = 0; v < vertexCount; v++) {
            System.out.println(v + " -> " + adjacency.get(v));
        }
    }

    private void validateVertex(int v) {
        if (v < 0 || v >= vertexCount) {
            throw new IllegalArgumentException(
                "Vertex " + v + " is invalid. Valid range: 0 to " + (vertexCount - 1)
            );
        }
    }

    /** Entry point for studying and testing the Digraph class. */
    public static void main(String[] args) {
        Digraph graph = createSampleDAG();

        graph.printGraph();
        System.out.println("V = " + graph.V());
        System.out.println("E = " + graph.E());

        System.out.println("\\nDegree information:");
        for (int v = 0; v < graph.V(); v++) {
            System.out.printf(
                "Vertex %d: in-degree = %d, out-degree = %d%n",
                v, graph.inDegree(v), graph.outDegree(v)
            );
        }

        System.out.println("\\nReversed graph:");
        graph.reverse().printGraph();
    }

    /** Shared sample graph used by the individual demonstration classes. */
    public static Digraph createSampleDAG() {
        Digraph graph = new Digraph(6);
        graph.addEdge(5, 2);
        graph.addEdge(5, 0);
        graph.addEdge(4, 0);
        graph.addEdge(4, 1);
        graph.addEdge(2, 3);
        graph.addEdge(3, 1);
        return graph;
    }

    public static Digraph createSampleCyclicGraph() {
        Digraph graph = new Digraph(4);
        graph.addEdge(0, 1);
        graph.addEdge(1, 2);
        graph.addEdge(2, 3);
        graph.addEdge(3, 1);
        return graph;
    }
}
