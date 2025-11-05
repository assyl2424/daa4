package graph.utils;

public class Metrics {
    public long dfsVisits = 0;
    public long edgesProcessed = 0;
    public long relaxations = 0;
    public long timeNs = 0;

    public void print(String name) {
        System.out.println("== " + name + " Metrics ==");
        System.out.println("DFS visits: " + dfsVisits);
        System.out.println("Edges processed: " + edgesProcessed);
        System.out.println("Relaxations: " + relaxations);
        System.out.println("Time (ns): " + timeNs);
        System.out.println("Time (ms): " + timeNs / 1_000_000.0);
        System.out.println();
    }
}
