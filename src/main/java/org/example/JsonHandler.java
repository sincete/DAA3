package org.example;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.lang.reflect.Type;
import java.nio.file.*;
import java.util.*;

public class JsonHandler {
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public static List<Graph> readGraphs(String filePath) throws IOException {
        String json = Files.readString(Path.of(filePath));
        JsonObject jsonObject = JsonParser.parseString(json).getAsJsonObject();
        JsonArray graphsArray = jsonObject.getAsJsonArray("graphs");

        List<Graph> graphs = new ArrayList<>();
        for (JsonElement elem : graphsArray) {
            JsonObject gObj = elem.getAsJsonObject();
            int id = gObj.get("id").getAsInt();

            Type listType = new TypeToken<List<String>>() {}.getType();
            List<String> nodes = gson.fromJson(gObj.get("nodes"), listType);

            List<Edge> edges = new ArrayList<>();
            JsonArray edgesArray = gObj.getAsJsonArray("edges");
            for (JsonElement e : edgesArray) {
                JsonObject eo = e.getAsJsonObject();
                edges.add(new Edge(
                        eo.get("from").getAsString(),
                        eo.get("to").getAsString(),
                        eo.get("weight").getAsDouble()
                ));
            }
            graphs.add(new Graph(id, nodes, edges));
        }
        return graphs;
    }

    public static void writeResults(String filePath, List<Map<String, Object>> results) throws IOException {
        Map<String, Object> output = new HashMap<>();
        output.put("results", results);
        String json = gson.toJson(output);
        Files.writeString(Path.of(filePath), json);
    }
}
