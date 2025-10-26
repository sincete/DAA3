package org.example;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class GraphDatasetGenerator {
    private final Random rnd;

    public GraphDatasetGenerator(long seed) {
        rnd = new Random(seed);
    }

    private List<String> genNodeNames(int n) {
        List<String> names = new ArrayList<>();
        for (int i = 0; i < n; i++) names.add("N" + i);
        return names;
    }

    private List<Edge> genEdges(List<String> nodes, double density) {
        int n = nodes.size();
        List<Edge> edges = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (rnd.nextDouble() <= density) {
                    double w = 1 + rnd.nextInt(20); // weight 1..20
                    edges.add(new Edge(nodes.get(i), nodes.get(j), w));
                }
            }
        }
        return edges;
    }

    public void generateAndSave(String outPath) throws IOException {
        List<Map<String, Object>> graphs = new ArrayList<>();
        int idCounter = 1;


        int[] smallSizes = {4,5,6};
        double[] densities = {0.4, 0.6, 0.9};
        for (int sz : smallSizes) {
            for (double d : densities) {
                Map<String,Object> g = new LinkedHashMap<>();
                List<String> nodes = genNodeNames(sz);
                List<Edge> edges = genEdges(nodes, d);
                g.put("id", idCounter++);
                g.put("nodes", nodes);
                g.put("edges", edges);
                graphs.add(g);
            }
        }


        int[] medSizes = {10,12,15};
        double[] medDens = {0.2, 0.4, 0.7};
        for (int sz : medSizes) {
            for (double d : medDens) {
                Map<String,Object> g = new LinkedHashMap<>();
                List<String> nodes = genNodeNames(sz);
                List<Edge> edges = genEdges(nodes, d);
                g.put("id", idCounter++);
                g.put("nodes", nodes);
                g.put("edges", edges);
                graphs.add(g);
            }
        }


        int[] largeSizes = {20,25,30};
        double[] largeDens = {0.05, 0.15, 0.3};
        for (int sz : largeSizes) {
            for (double d : largeDens) {
                Map<String,Object> g = new LinkedHashMap<>();
                List<String> nodes = genNodeNames(sz);
                List<Edge> edges = genEdges(nodes, d);
                g.put("id", idCounter++);
                g.put("nodes", nodes);
                g.put("edges", edges);
                graphs.add(g);
            }
        }


        Map<String, Object> wrapper = new LinkedHashMap<>();
        wrapper.put("graphs", graphs);
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        try (FileWriter fw = new FileWriter(outPath)) {
            gson.toJson(wrapper, fw);
        }
    }


    public static void main(String[] args) throws IOException {
        String out = "src/main/resources/assign_3_input.json";
        GraphDatasetGenerator gen = new GraphDatasetGenerator(12345L); // seed for reproducibility
        gen.generateAndSave(out);
        System.out.println("Generated dataset in " + out);
    }
}
