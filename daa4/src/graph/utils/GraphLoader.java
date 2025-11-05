package graph.utils;

import java.io.FileReader;
import java.io.IOException;
import org.json.simple.*;
import org.json.simple.parser.*;

public class GraphLoader {
    public static Graph loadGraphFromJson(String file) throws IOException, ParseException {
        JSONParser parser = new JSONParser();
        JSONObject obj = (JSONObject) parser.parse(new FileReader(file));

        int n = ((Long) obj.get("n")).intValue();
        JSONArray edges = (JSONArray) obj.get("edges");
        Graph g = new Graph(n);

        for (Object eo : edges) {
            JSONObject e = (JSONObject) eo;
            int from = ((Long) e.get("from")).intValue();
            int to = ((Long) e.get("to")).intValue();
            double w = e.containsKey("weight") ? ((Number) e.get("weight")).doubleValue() : 1.0;
            g.addEdge(from, to, w);
        }
        return g;
    }
}
