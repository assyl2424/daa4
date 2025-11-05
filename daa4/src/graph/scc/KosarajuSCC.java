package graph.scc;

import graph.utils.*;
import java.util.*;

public class KosarajuSCC {
    private Graph g;
    private Metrics metrics;
    private boolean[] visited;
    private Stack<Integer> stack = new Stack<>();
    private List<List<Integer>> sccs = new ArrayList<>();

    public KosarajuSCC(Graph g, Metrics metrics) {
        this.g = g;
        this.metrics = metrics;
    }

    public void run() {
        long start = System.nanoTime();
        int n = g.n;
        visited = new boolean[n];

        for (int i = 0; i < n; i++)
            if (!visited[i]) dfs1(i);

        Graph gt = transpose(g);
        Arrays.fill(visited, false);

        while (!stack.isEmpty()) {
            int v = stack.pop();
            if (!visited[v]) {
                List<Integer> comp = new ArrayList<>();
                dfs2(gt, v, comp);
                sccs.add(comp);
            }
        }
        metrics.timeNs = System.nanoTime() - start;
    }

    private void dfs1(int v) {
        metrics.dfsVisits++;
        visited[v] = true;
        for (Edge e : g.getEdges(v)) {
            metrics.edgesProcessed++;
            if (!visited[e.to]) dfs1(e.to);
        }
        stack.push(v);
    }

    private void dfs2(Graph gt, int v, List<Integer> comp) {
        visited[v] = true;
        comp.add(v);
        for (Edge e : gt.getEdges(v)) {
            metrics.edgesProcessed++;
            if (!visited[e.to]) dfs2(gt, e.to, comp);
        }
    }

    private Graph transpose(Graph g) {
        Graph gt = new Graph(g.n);
        for (int u = 0; u < g.n; u++)
            for (Edge e : g.getEdges(u))
                gt.addEdge(e.to, e.from, e.weight);
        return gt;
    }

    public List<List<Integer>> getSCCs() {
        return sccs;
    }
}
