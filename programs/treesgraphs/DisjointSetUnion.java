package treesgraphs;

/**
 * Disjoint Set Union (Union-Find) with path compression and union by rank.
 */
public class DisjointSetUnion {

    private final int[] parent;
    private final int[] rank;
    private int componentCount;

    public DisjointSetUnion(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("Element count must be positive.");
        }
        this.parent = new int[n];
        this.rank = new int[n];
        this.componentCount = n;
        for (int i = 0; i < n; i++) parent[i] = i;
    }

    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public boolean union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);
        if (rootA == rootB) return false;
        if (rank[rootA] < rank[rootB]) {
            parent[rootA] = rootB;
        } else if (rank[rootA] > rank[rootB]) {
            parent[rootB] = rootA;
        } else {
            parent[rootB] = rootA;
            rank[rootA]++;
        }
        componentCount--;
        return true;
    }

    public boolean connected(int a, int b) {
        return find(a) == find(b);
    }

    public int getComponentCount() {
        return componentCount;
    }

    public static void main(String[] args) {
        DisjointSetUnion dsu = new DisjointSetUnion(5);
        dsu.union(0, 1);
        dsu.union(1, 2);
        System.out.println("Connected(0,2)=" + dsu.connected(0, 2) + ", Components=" + dsu.getComponentCount());
    }
}
