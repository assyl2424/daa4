package graph.utils;

import java.util.*;

public class Graph {
    public int n;
    public List<List<Edge>> adj;

    public Graph(int n) {
        this.n = n;
        adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
    }

    public void addEdge(int from, int to, double weight) {
        adj.get(from).add(new Edge(from, to, weight));
    }

    public List<Edge> getEdges(int v) {
        return adj.get(v);
    }
}
