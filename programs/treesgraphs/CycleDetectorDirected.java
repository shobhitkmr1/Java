package treesgraphs;

import java.util.ArrayList;
import java.util.List;

/**
 * Detects directed cycles using 3-state (UNVISITED, VISITING, VISITED) DFS coloring.
 */
public class CycleDetectorDirected {

    /**
     * Returns true if the directed graph contains at least one cycle.
     */
    public static boolean hasCycle(int numVertices, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>(numVertices);
        for (int i = 0; i < numVertices; i++) adj.add(new ArrayList<>());
        for (int[] edge : edges) adj.get(edge[0]).add(edge[1]);

        int[] state = new int[numVertices]; // 0=unvisited, 1=visiting, 2=visited
        for (int i = 0; i < numVertices; i++) {
            if (state[i] == 0 && dfsHasCycle(i, adj, state)) {
                return true;
            }
        }
        return false;
    }

    private static boolean dfsHasCycle(int u, List<List<Integer>> adj, int[] state) {
        state[u] = 1;
        for (int v : adj.get(u)) {
            if (state[v] == 1) return true;
            if (state[v] == 0 && dfsHasCycle(v, adj, state)) return true;
        }
        state[u] = 2;
        return false;
    }

    public static void main(String[] args) {
        int[][] cyclic = {{0, 1}, {1, 2}, {2, 0}};
        System.out.println("Has directed cycle: " + hasCycle(3, cyclic));
    }
}
