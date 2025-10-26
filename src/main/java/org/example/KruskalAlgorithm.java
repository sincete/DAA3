package org.example;

import java.util.*;

public class KruskalAlgorithm {
    private long operationsCount = 0;
    private long comparisonsCount = 0;
    private long unionsCount = 0;

    private static class UnionFind {
        private final Map<String, String> parent = new HashMap<>();

        void makeSet(Collection<String> nodes) {
            for (String node : nodes) parent.put(node, node);
        }

        String find(String node) {
            if (!parent.get(node).equals(node)) {
                parent.put(node, find(parent.get(node)));
            }
            return parent.get(node);
        }

        void unionRoots(Map<String,String> parent, String root1, String root2) {
            parent.put(root1, root2);
        }
    }

    public MSTResult findMST(Graph graph) {
        long startTime = System.nanoTime();
        operationsCount = 0;
        comparisonsCount = 0;
        unionsCount = 0;

        List<Edge> sortedEdges = new ArrayList<>(graph.edges);
        Collections.sort(sortedEdges);
        operationsCount += sortedEdges.size(); // rough count for sorting step

        UnionFind uf = new UnionFind();
        uf.makeSet(graph.nodes);

        List<Edge> mstEdges = new ArrayList<>();
        double totalCost = 0.0;


        Map<String, String> parent = new HashMap<>();
        for (String n : graph.nodes) parent.put(n, n);

        java.util.function.Function<String, String> find = new java.util.function.Function<>() {
            @Override
            public String apply(String node) {
                String p = parent.get(node);
                if (!p.equals(node)) {
                    String root = this.apply(p);
                    parent.put(node, root);
                    return root;
                }
                return p;
            }
        };

        for (Edge edge : sortedEdges) {
            comparisonsCount++; operationsCount++; // comparing roots
            String root1 = find.apply(edge.from);
            String root2 = find.apply(edge.to);

            if (!root1.equals(root2)) {

                parent.put(root1, root2);
                unionsCount++; operationsCount++;
                mstEdges.add(edge);
                totalCost += edge.weight;
            }
            if (mstEdges.size() == graph.nodes.size() - 1) break;
        }

        long endTime = System.nanoTime();
        double executionTimeMs = (endTime - startTime) / 1_000_000.0;

        long totalOps = operationsCount;
        return new MSTResult(mstEdges, totalCost, totalOps, comparisonsCount, unionsCount, executionTimeMs);
    }
}
