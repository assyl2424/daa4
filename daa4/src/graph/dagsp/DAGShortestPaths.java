package graph.dagsp;

import graph.utils.*;
import java.util.*;

public class DAGShortestPaths {
    private Graph g;
    private Metrics metrics;

    public DAGShortestPaths(Graph g, Metrics metrics) {
        this.g = g;
        this.metrics = metrics;
    }

    public double[] shortest(int src, List<Integer> topo) {
        long start = System.nanoTime();
        double[] dist = new double[g.n];
        Arrays.fill(dist, Double.POSITIVE_INFINITY);
        dist[src] = 0;

        for (int u : topo)
            if (dist[u] != Double.POSITIVE_INFINITY)
                for (Edge e : g.getEdges(u)) {
                    metrics.relaxations++;
                    if (dist[e.to] > dist[u] + e.weight)
                        dist[e.to] = dist[u] + e.weight;
                }

        metrics.timeNs = System.nanoTime() - start;
        return dist;
    }

    public double[] longest(int src, List<Integer> topo) {
        long start = System.nanoTime();
        double[] dist = new double[g.n];
        Arrays.fill(dist, Double.NEGATIVE_INFINITY);
        dist[src] = 0;

        for (int u : topo)
            if (dist[u] != Double.NEGATIVE_INFINITY)
                for (Edge e : g.getEdges(u)) {
                    metrics.relaxations++;
                    if (dist[e.to] < dist[u] + e.weight)
                        dist[e.to] = dist[u] + e.weight;
                }

        metrics.timeNs = System.nanoTime() - start;
        return dist;
    }
}
