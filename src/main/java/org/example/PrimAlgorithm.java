package org.example;

import java.util.*;

public class PrimAlgorithm {
    private long operationsCount = 0;
    private long comparisonsCount = 0;
    private long unionsCount = 0; // Prim не делает union, но оставим поле

    public MSTResult findMST(Graph graph) {
        long startTime = System.nanoTime();
        operationsCount = 0;
        comparisonsCount = 0;
        unionsCount = 0;

        if (graph.nodes.isEmpty()) {
            return new MSTResult(Collections.emptyList(), 0, 0, 0, 0, 0);
        }

        Set<String> visited = new HashSet<>();
        List<Edge> mstEdges = new ArrayList<>();
        double totalCost = 0.0;

        PriorityQueue<Edge> pq = new PriorityQueue<>();
        String startNode = graph.nodes.iterator().next();
        visited.add(startNode);
        operationsCount++;

        for (Edge e : graph.edges) {
            if (e.from.equals(startNode) || e.to.equals(startNode)) {
                pq.add(e);
                operationsCount++;
            }
        }

        while (!pq.isEmpty() && mstEdges.size() < graph.nodes.size() - 1) {
            Edge edge = pq.poll();
            operationsCount++;


            comparisonsCount++; operationsCount++;
            String nextNode = visited.contains(edge.from) ? edge.to : edge.from;


            comparisonsCount++; operationsCount++;
            if (visited.contains(nextNode)) continue;

            visited.add(nextNode);
            mstEdges.add(edge);
            totalCost += edge.weight;
            operationsCount++;


            for (Edge e : graph.edges) {
                comparisonsCount++; // check if edge connects to nextNode and other not visited
                if ((e.from.equals(nextNode) && !visited.contains(e.to)) ||
                        (e.to.equals(nextNode) && !visited.contains(e.from))) {
                    pq.add(e);
                    operationsCount++;
                }
            }
        }

        long endTime = System.nanoTime();
        double executionTimeMs = (endTime - startTime) / 1_000_000.0;

        long totalOps = operationsCount;
        return new MSTResult(mstEdges, totalCost, totalOps, comparisonsCount, unionsCount, executionTimeMs);
    }
}
