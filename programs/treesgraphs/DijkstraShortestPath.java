package treesgraphs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Computes single-source shortest path distances on a non-negative weighted graph using Dijkstra's algorithm.
 */
public class DijkstraShortestPath {

    private record Edge(int to, int weight) {}
    private record NodeDist(int node, int dist) {}

    /**
     * Returns shortest distances from {@code source} to every vertex (Integer.MAX_VALUE if unreachable).
     */
    public static int[] shortestPaths(int numVertices, int[][] weightedEdges, int source) {
        if (source < 0 || source >= numVertices) {
            throw new IllegalArgumentException("Source vertex out of range.");
        }
        List<List<Edge>> adj = new ArrayList<>(numVertices);
        for (int i = 0; i < numVertices; i++) adj.add(new ArrayList<>());
        for (int[] e : weightedEdges) {
            if (e[2] < 0) throw new IllegalArgumentException("Edge weights must be non-negative.");
            adj.get(e[0]).add(new Edge(e[1], e[2]));
        }

        int[] dist = new int[numVertices];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[source] = 0;

        PriorityQueue<NodeDist> pq = new PriorityQueue<>(Comparator.comparingInt(NodeDist::dist));
        pq.add(new NodeDist(source, 0));

        while (!pq.isEmpty()) {
            NodeDist cur = pq.poll();
            if (cur.dist > dist[cur.node]) continue;
            for (Edge edge : adj.get(cur.node)) {
                int nextDist = cur.dist + edge.weight;
                if (nextDist < dist[edge.to]) {
                    dist[edge.to] = nextDist;
                    pq.add(new NodeDist(edge.to, nextDist));
                }
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        int[][] edges = {{0, 1, 4}, {0, 2, 1}, {2, 1, 2}, {1, 3, 1}, {2, 3, 5}};
        System.out.println("Shortest distances from 0: " + Arrays.toString(shortestPaths(4, edges, 0)));
    }
}
