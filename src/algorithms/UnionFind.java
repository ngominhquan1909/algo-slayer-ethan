public class UnionFind {

    private final int[] parent;
    private final int[] rank;
    private int components;

    public UnionFind(int n) {
        parent = new int[n];
        rank = new int[n];
        components = n;

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
    }

    // Find the representative of a set
    // Path Compression
    public int find(int x) {

        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    // Merge two sets
    // Union by Rank
    public boolean union(int x, int y) {

        int rootX = find(x);
        int rootY = find(y);

        // Already in the same set
        if (rootX == rootY) {
            return false;
        }

        // Attach the shorter tree under the taller tree
        if (rank[rootX] < rank[rootY]) {
            parent[rootX] = rootY;
        } 
        else if (rank[rootX] > rank[rootY]) {
            parent[rootY] = rootX;
        } 
        else {
            parent[rootY] = rootX;
            rank[rootX]++;
        }

        components--;
        return true;
    }

    // Check whether two elements belong to the same set
    public boolean connected(int x, int y) {
        return find(x) == find(y);
    }

    // Return the number of disjoint components
    public int getComponents() {
        return components;
    }

    public static void main(String[] args) {

        UnionFind uf = new UnionFind(7);

        uf.union(0, 1);
        uf.union(1, 2);
        uf.union(3, 4);
        uf.union(5, 6);

        System.out.println("0 and 2 connected: "
                + uf.connected(0, 2));

        System.out.println("0 and 4 connected: "
                + uf.connected(0, 4));

        System.out.println("Number of components: "
                + uf.getComponents());

        uf.union(2, 4);

        System.out.println("0 and 4 connected: "
                + uf.connected(0, 4));

        System.out.println("Number of components: "
                + uf.getComponents());
    }
}
