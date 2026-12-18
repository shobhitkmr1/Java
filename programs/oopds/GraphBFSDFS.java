package oopds;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Adjacency-list graph supporting Breadth-First Search (BFS) and Depth-First Search (DFS).
 */
public class GraphBFSDFS {

    private final Map<Integer, Set<Integer>> adjacency = new HashMap<>();

    public void addEdge(int u, int v, boolean bidirectional) {
        adjacency.computeIfAbsent(u, k -> new LinkedHashSet<>()).add(v);
        adjacency.computeIfAbsent(v, k -> new LinkedHashSet<>());
        if (bidirectional) {
            adjacency.get(v).add(u);
        }
    }

    public List<Integer> bfs(int start) {
        List<Integer> order = new ArrayList<>();
        if (!adjacency.containsKey(start)) {
            return order;
        }
        Set<Integer> visited = new HashSet<>();
        Deque<Integer> queue = new ArrayDeque<>();
        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int neighbor : adjacency.get(node)) {
                if (visited.add(neighbor)) {
                    queue.add(neighbor);
                }
            }
        }
        return order;
    }

    public List<Integer> dfs(int start) {
        List<Integer> order = new ArrayList<>();
        if (!adjacency.containsKey(start)) {
            return order;
        }
        dfsVisit(start, new HashSet<>(), order);
        return order;
    }

    private void dfsVisit(int node, Set<Integer> visited, List<Integer> order) {
        visited.add(node);
        order.add(node);
        for (int neighbor : adjacency.get(node)) {
            if (!visited.contains(neighbor)) {
                dfsVisit(neighbor, visited, order);
            }
        }
    }

    public static void main(String[] args) {
        GraphBFSDFS graph = new GraphBFSDFS();
        graph.addEdge(0, 1, true);
        graph.addEdge(0, 2, true);
        graph.addEdge(1, 3, true);
        graph.addEdge(2, 4, true);
        System.out.println("BFS(0): " + graph.bfs(0));
        System.out.println("DFS(0): " + graph.dfs(0));
    }
}
