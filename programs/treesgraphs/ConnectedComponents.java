package treesgraphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * Counts connected components in an undirected graph using BFS traversal.
 */
public class ConnectedComponents {

    public static int countComponents(int numVertices, int[][] edges) {
        if (numVertices < 0) {
            throw new IllegalArgumentException("Vertex count cannot be negative.");
        }
        List<List<Integer>> adj = new ArrayList<>(numVertices);
        for (int i = 0; i < numVertices; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }

        boolean[] visited = new boolean[numVertices];
        int components = 0;
        for (int start = 0; start < numVertices; start++) {
            if (!visited[start]) {
                components++;
                bfs(start, adj, visited);
            }
        }
        return components;
    }

    private static void bfs(int start, List<List<Integer>> adj, boolean[] visited) {
        Deque<Integer> q = new ArrayDeque<>();
        visited[start] = true;
        q.add(start);
        while (!q.isEmpty()) {
            int u = q.poll();
            for (int v : adj.get(u)) {
                if (!visited[v]) {
                    visited[v] = true;
                    q.add(v);
                }
            }
        }
    }

    public static void main(String[] args) {
        int[][] edges = {{0, 1}, {1, 2}, {3, 4}};
        System.out.println("Connected components (5 vertices): " + countComponents(5, edges));
    }
}
