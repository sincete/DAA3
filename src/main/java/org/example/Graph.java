package org.example;

import java.util.List;

public class Graph {
    public int id;
    public List<String> nodes;
    public List<Edge> edges;

    public Graph() {
        this.id = 0;
        this.nodes = new java.util.ArrayList<>();
        this.edges = new java.util.ArrayList<>();
    }

    public Graph(int id, List<String> nodes, List<Edge> edges) {
        this.id = id;
        this.nodes = nodes;
        this.edges = edges;
    }
}