package treesgraphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * Computes topological ordering of a Directed Acyclic Graph using Kahn's BFS algorithm.
 */
public class TopologicalSort {

    /**
     * Returns a valid topological ordering of vertices 0..numVertices-1,
     * or throws IllegalStateException if a cycle exists.
     */
    public static List<Integer> sort(int numVertices, int[][] edges) {
        if (numVertices < 0) {
            throw new IllegalArgumentException("Vertex count cannot be negative.");
        }
        List<List<Integer>> adj = new ArrayList<>(numVertices);
        int[] inDegree = new int[numVertices];
        for (int i = 0; i < numVertices; i++) adj.add(new ArrayList<>());
        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            inDegree[edge[1]]++;
        }

        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < numVertices; i++) {
            if (inDegree[i] == 0) queue.add(i);
        }

        List<Integer> order = new ArrayList<>(numVertices);
        while (!queue.isEmpty()) {
            int u = queue.poll();
            order.add(u);
            for (int v : adj.get(u)) {
                if (--inDegree[v] == 0) queue.add(v);
            }
        }
        if (order.size() != numVertices) {
            throw new IllegalStateException("Graph contains a cycle; topological ordering does not exist.");
        }
        return order;
    }

    public static void main(String[] args) {
        int[][] edges = {{5, 2}, {5, 0}, {4, 0}, {4, 1}, {2, 3}, {3, 1}};
        System.out.println("Topological order: " + sort(6, edges));
    }
}
