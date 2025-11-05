package graph.scc;

import graph.utils.*;
import java.util.*;

public class TarjanSCC {
    private Graph g;
    private int[] disc, low;
    private boolean[] onStack;
    private Deque<Integer> stack;
    private int time = 0;
    private Metrics metrics;
    private List<List<Integer>> sccs = new ArrayList<>();

    public TarjanSCC(Graph g, Metrics metrics) {
        this.g = g;
        this.metrics = metrics;
        int n = g.n;
        disc = new int[n];
        low = new int[n];
        onStack = new boolean[n];
        Arrays.fill(disc, -1);
        stack = new ArrayDeque<>();
    }

    public void run() {
        long start = System.nanoTime();
        for (int i = 0; i < g.n; i++)
            if (disc[i] == -1) dfs(i);
        metrics.timeNs = System.nanoTime() - start;
    }

    private void dfs(int u) {
        metrics.dfsVisits++;
        disc[u] = low[u] = time++;
        stack.push(u);
        onStack[u] = true;

        for (Edge e : g.getEdges(u)) {
            metrics.edgesProcessed++;
            int v = e.to;
            if (disc[v] == -1) {
                dfs(v);
                low[u] = Math.min(low[u], low[v]);
            } else if (onStack[v]) {
                low[u] = Math.min(low[u], disc[v]);
            }
        }

        if (low[u] == disc[u]) {
            List<Integer> comp = new ArrayList<>();
            int v;
            do {
                v = stack.pop();
                onStack[v] = false;
                comp.add(v);
            } while (v != u);
            sccs.add(comp);
        }
    }

    public List<List<Integer>> getSCCs() {
        return sccs;
    }
}
