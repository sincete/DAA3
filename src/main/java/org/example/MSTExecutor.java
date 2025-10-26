package org.example;

import java.util.List;

public class MSTExecutor {
    public static void main(String[] args) {
        String inputPath = "src/main/resources/input.json";
        String outputPath = "src/main/resources/output.json";

        System.out.println("Loading graphs...");
        List<Graph> graphs = GraphLoader.loadGraphs(inputPath);
        if (graphs.isEmpty()) {
            System.out.println("No graphs found.");
            return;
        }

        for (Graph graph : graphs) {
            System.out.println("\nProcessing Graph ID: " + graph.id);

            KruskalAlgorithm kruskal = new KruskalAlgorithm();
            MSTResult kruskalResult = kruskal.findMST(graph);

            PrimAlgorithm prim = new PrimAlgorithm();
            MSTResult primResult = prim.findMST(graph);

            ResultSaver.saveResults(graph, kruskalResult, primResult, outputPath);

            System.out.println("Done for Graph " + graph.id);
            System.out.println("Kruskal -> cost: " + kruskalResult.totalCost +
                    ", time: " + kruskalResult.executionTimeMs + " ms, ops: " + kruskalResult.operationsCount);
            System.out.println("Prim -> cost: " + primResult.totalCost +
                    ", time: " + primResult.executionTimeMs + " ms, ops: " + primResult.operationsCount);
        }

        System.out.println("\nAll graphs processed!");
    }
}
