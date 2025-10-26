package org.example;

import java.util.*;

public class MSTValidator {


    public static boolean hasCorrectEdgeCount(Graph g, MSTResult res) {
        return res.mstEdges.size() == Math.max(0, g.nodes.size() - 1);
    }


    public static boolean isAcyclic(Graph g, MSTResult res) {
        Map<String, String> parent = new HashMap<>();
        for (String v : g.nodes) parent.put(v, v);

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

        for (Edge e : res.mstEdges) {
            String r1 = find.apply(e.from);
            String r2 = find.apply(e.to);
            if (r1.equals(r2)) return false; // cycle
            parent.put(r1, r2);
        }
        return true;
    }


    public static boolean isConnected(Graph g, MSTResult res) {
        if (g.nodes.isEmpty()) return true;
        if (res.mstEdges.isEmpty()) return g.nodes.size() <= 1;

        Map<String, List<String>> adj = new HashMap<>();
        for (String v : g.nodes) adj.put(v, new ArrayList<>());
        for (Edge e : res.mstEdges) {
            adj.get(e.from).add(e.to);
            adj.get(e.to).add(e.from);
        }

        Set<String> seen = new HashSet<>();
        Queue<String> q = new ArrayDeque<>();
        String start = g.nodes.get(0);
        q.add(start); seen.add(start);

        while (!q.isEmpty()) {
            String cur = q.poll();
            for (String nb : adj.get(cur)) {
                if (!seen.contains(nb)) { seen.add(nb); q.add(nb); }
            }
        }
        return seen.size() == g.nodes.size();
    }


    public static boolean isOriginalGraphDisconnected(Graph g) {
        if (g.nodes.isEmpty()) return false;
        Map<String, List<String>> adj = new HashMap<>();
        for (String v : g.nodes) adj.put(v, new ArrayList<>());
        for (Edge e : g.edges) {
            adj.get(e.from).add(e.to);
            adj.get(e.to).add(e.from);
        }
        Set<String> seen = new HashSet<>();
        Queue<String> q = new ArrayDeque<>();
        String start = g.nodes.get(0);
        q.add(start); seen.add(start);

        while (!q.isEmpty()) {
            String cur = q.poll();
            for (String nb : adj.get(cur)) {
                if (!seen.contains(nb)) { seen.add(nb); q.add(nb); }
            }
        }
        return seen.size() != g.nodes.size();
    }
}
