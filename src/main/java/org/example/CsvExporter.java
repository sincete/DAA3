package org.example;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;

import java.io.*;
import java.lang.reflect.Type;
import java.nio.file.*;
import java.util.*;

public class CsvExporter {

    public static void export(String outputJsonPath, String csvOutPath) throws IOException {
        if (!Files.exists(Path.of(outputJsonPath))) {
            System.out.println("Output JSON not found: " + outputJsonPath);
            return;
        }
        String json = Files.readString(Path.of(outputJsonPath));
        JsonObject root = JsonParser.parseString(json).getAsJsonObject();
        JsonArray results = root.getAsJsonArray("results");
        try (PrintWriter pw = new PrintWriter(new FileWriter(csvOutPath))) {
            pw.println("graph_id,vertices,edges,algorithm,total_cost,execution_time_ms,operations_count,comparisons_count,unions_count");
            for (JsonElement elem : results) {
                JsonObject obj = elem.getAsJsonObject();
                int graphId = obj.get("graph_id").getAsInt();
                JsonObject inputStats = obj.getAsJsonObject("input_stats");
                int vertices = inputStats.get("vertices").getAsInt();
                int edges = inputStats.get("edges").getAsInt();

                JsonObject kr = obj.getAsJsonObject("kruskal");
                pw.printf("%d,%d,%d,Kruskal,%.4f,%.6f,%d,%d,%d%n",
                        graphId, vertices, edges,
                        kr.get("total_cost").getAsDouble(),
                        kr.get("execution_time_ms").getAsDouble(),
                        kr.get("operations_count").getAsLong(),
                        kr.has("comparisons_count") ? kr.get("comparisons_count").getAsLong() : 0,
                        kr.has("unions_count") ? kr.get("unions_count").getAsLong() : 0
                );

                JsonObject pr = obj.getAsJsonObject("prim");
                pw.printf("%d,%d,%d,Prim,%.4f,%.6f,%d,%d,%d%n",
                        graphId, vertices, edges,
                        pr.get("total_cost").getAsDouble(),
                        pr.get("execution_time_ms").getAsDouble(),
                        pr.get("operations_count").getAsLong(),
                        pr.has("comparisons_count") ? pr.get("comparisons_count").getAsLong() : 0,
                        pr.has("unions_count") ? pr.get("unions_count").getAsLong() : 0
                );
            }
        }
        System.out.println("CSV exported to " + csvOutPath);
    }


    public static void main(String[] args) throws IOException {
        String json = "src/main/resources/output.json";
        String csv = "src/main/resources/results_summary.csv";

        export(json, csv);
    }
}
