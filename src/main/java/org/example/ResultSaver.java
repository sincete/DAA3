package org.example;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.lang.reflect.Type;
import java.nio.file.*;
import java.util.*;

public class ResultSaver {
    public static void saveResults(Graph graph, MSTResult kruskal, MSTResult prim, String filePath) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        List<Map<String, Object>> allResults;

        try {
            if (Files.exists(Path.of(filePath))) {
                String json = Files.readString(Path.of(filePath));
                if (!json.isBlank()) {
                    JsonObject obj = JsonParser.parseString(json).getAsJsonObject();
                    Type listType = new TypeToken<List<Map<String, Object>>>(){}.getType();
                    allResults = gson.fromJson(obj.get("results"), listType);
                    if (allResults == null) allResults = new ArrayList<>();
                } else {
                    allResults = new ArrayList<>();
                }
            } else {
                allResults = new ArrayList<>();
            }
        } catch (IOException e) {
            System.out.println("error reading previous results: " + e.getMessage());
            allResults = new ArrayList<>();
        }

        Map<String, Object> g = new LinkedHashMap<>();
        g.put("graph_id", graph.id);

        Map<String, Integer> inputStats = new LinkedHashMap<>();
        inputStats.put("vertices", graph.nodes.size());
        inputStats.put("edges", graph.edges.size());
        g.put("input_stats", inputStats);

        g.put("kruskal", toAlgMap(kruskal));
        g.put("prim", toAlgMap(prim));

        allResults.add(g);
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("results", allResults);

        try (FileWriter w = new FileWriter(filePath)) {
            gson.toJson(out, w);
        } catch (IOException e) {
            System.out.println("error saving results: " + e.getMessage());
        }
    }

    private static Map<String, Object> toAlgMap(MSTResult r) {
        Map<String, Object> m = new LinkedHashMap<>();
        List<Map<String, Object>> edges = new ArrayList<>();
        for (Edge e : r.mstEdges) {
            Map<String, Object> em = new LinkedHashMap<>();
            em.put("from", e.from);
            em.put("to", e.to);
            em.put("weight", e.weight);
            edges.add(em);
        }
        m.put("mst_edges", edges);
        m.put("total_cost", r.totalCost);
        m.put("operations_count", r.operationsCount);
        m.put("comparisons_count", r.comparisonsCount);
        m.put("unions_count", r.unionsCount);
        m.put("execution_time_ms", r.executionTimeMs);
        return m;
    }
}
