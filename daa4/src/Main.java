import graph.utils.*;
import graph.scc.*;
import graph.topo.*;
import graph.dagsp.*;
import org.json.simple.parser.ParseException;
import java.io.IOException;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException, ParseException {
        String file = "data/tasks1.json";
        Graph g = GraphLoader.loadGraphFromJson(file);
        System.out.println("Graph loaded with " + g.n + " nodes.\n");

        // Tarjan SCC
        Metrics m1 = new Metrics();
        TarjanSCC tarjan = new TarjanSCC(g, m1);
        tarjan.run();
        System.out.println("Tarjan SCCs:");
        print(tarjan.getSCCs());
        m1.print("Tarjan");

        // Kosaraju SCC
        Metrics m2 = new Metrics();
        KosarajuSCC kosa = new KosarajuSCC(g, m2);
        kosa.run();
        System.out.println("Kosaraju SCCs:");
        print(kosa.getSCCs());
        m2.print("Kosaraju");

        // Build condensation graph (DAG)
        Graph dag = buildCondensationGraph(g, tarjan.getSCCs());
        System.out.println("Condensation graph (DAG) with " + dag.n + " nodes.\n");

        // Topological sort
        Metrics m3 = new Metrics();
        List<Integer> topo = TopologicalSort.kahn(dag, m3);
        System.out.println("Topological order: " + topo);
        m3.print("Topological Sort");

        // Shortest / Longest paths
        Metrics m4 = new Metrics();
        DAGShortestPaths sp = new DAGShortestPaths(dag, m4);
        double[] shortest = sp.shortest(0, topo);
        double[] longest = sp.longest(0, topo);
        System.out.println("Shortest distances: " + Arrays.toString(shortest));
        System.out.println("Longest distances: " + Arrays.toString(longest));
        m4.print("DAG Paths");
    }

    private static void print(List<List<Integer>> sccs) {
        int i = 1;
        for (List<Integer> c : sccs)
            System.out.println("SCC #" + i++ + ": " + c);
        System.out.println();
    }

    private static Graph buildCondensationGraph(Graph g, List<List<Integer>> sccs) {
        int n = sccs.size();
        Graph dag = new Graph(n);
        int[] compId = new int[g.n];
        for (int i = 0; i < sccs.size(); i++)
            for (int v : sccs.get(i)) compId[v] = i;

        Set<String> added = new HashSet<>();
        for (int u = 0; u < g.n; u++)
            for (Edge e : g.getEdges(u)) {
                int a = compId[u], b = compId[e.to];
                if (a != b && added.add(a + "-" + b))
                    dag.addEdge(a, b, e.weight);
            }
        return dag;
    }
}
