package org.example;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MSTAlgorithmsTest {

    @Test
    public void testMSTAlgorithmsProduceSameCost() {
        Graph graph = new Graph();
        graph.nodes = List.of("A", "B", "C", "D");
        graph.edges = List.of(
                new Edge("A", "B", 1),
                new Edge("B", "C", 2),
                new Edge("C", "D", 3),
                new Edge("A", "D", 4),
                new Edge("B", "D", 5)
        );

        KruskalAlgorithm kruskal = new KruskalAlgorithm();
        PrimAlgorithm prim = new PrimAlgorithm();

        MSTResult kruskalResult = kruskal.findMST(graph);
        MSTResult primResult = prim.findMST(graph);


        assertEquals(kruskalResult.totalCost, primResult.totalCost, 0.0001);


        assertEquals(graph.nodes.size() - 1, kruskalResult.mstEdges.size());
        assertEquals(graph.nodes.size() - 1, primResult.mstEdges.size());


        assertTrue(kruskalResult.executionTimeMs >= 0);
        assertTrue(primResult.executionTimeMs >= 0);
        assertTrue(kruskalResult.operationsCount >= 0);
        assertTrue(primResult.operationsCount >= 0);
    }

    @Test
    public void testDisconnectedGraphHandled() {
        Graph graph = new Graph();
        graph.nodes = List.of("A", "B", "C");
        graph.edges = List.of(
                new Edge("A", "B", 1)

        );

        KruskalAlgorithm kruskal = new KruskalAlgorithm();
        MSTResult result = kruskal.findMST(graph);


        assertTrue(result.mstEdges.size() < graph.nodes.size() - 1);
    }
}
