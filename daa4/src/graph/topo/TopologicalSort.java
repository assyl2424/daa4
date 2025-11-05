package graph.topo;

import graph.utils.*;
import java.util.*;

public class TopologicalSort {
    public static List<Integer> kahn(Graph g, Metrics metrics) {
        long start = System.nanoTime();
        int n = g.n;
        int[] indeg = new int[n];
        for (int i = 0; i < n; i++)
            for (Edge e : g.getEdges(i))
                indeg[e.to]++;

        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < n; i++)
            if (indeg[i] == 0) q.add(i);

        List<Integer> order = new ArrayList<>();
        while (!q.isEmpty()) {
            int u = q.poll();
            order.add(u);
            for (Edge e : g.getEdges(u)) {
                metrics.edgesProcessed++;
                indeg[e.to]--;
                if (indeg[e.to] == 0) q.add(e.to);
            }
        }
        metrics.timeNs = System.nanoTime() - start;
        return order;
    }
}
