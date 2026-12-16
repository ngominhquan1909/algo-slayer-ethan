import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Topological sorting using DFS postorder. Only valid for DAGs. */
public class TopologicalSortDFS {
    private final boolean[] visited;
    private final boolean[] onPath;
    private final List<Integer> order;
    private boolean hasCycle;

    public TopologicalSortDFS(Digraph graph) {
        int n = graph.V();
        visited = new boolean[n];
        onPath = new boolean[n];
        order = new ArrayList<>();
        hasCycle = false;

        for (int v = 0; v < n; v++) {
            if (!visited[v]) {
                dfs(graph, v);
            }
        }

        if (!hasCycle) {
            Collections.reverse(order);
        } else {
            order.clear();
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
        order.add(vertex);
    }

    public boolean hasCycle() {
        return hasCycle;
    }

    public List<Integer> getOrder() {
        if (hasCycle) {
            throw new IllegalStateException(
                "Topological ordering does not exist because the graph has a cycle."
            );
        }
        return Collections.unmodifiableList(order);
    }

    public static void main(String[] args) {
        Digraph graph = Digraph.createSampleDAG();
        TopologicalSortDFS sorter = new TopologicalSortDFS(graph);

        if (sorter.hasCycle()) {
            System.out.println("Graph contains a cycle; no topological order.");
        } else {
            System.out.println("Topological order (DFS): " + sorter.getOrder());
        }
    }
}
