package org.example;

import java.util.List;

public class MSTResult {
    public List<Edge> mstEdges;
    public double totalCost;
    public long operationsCount;
    public long comparisonsCount;
    public long unionsCount;
    public double executionTimeMs;

    public MSTResult(List<Edge> mstEdges, double totalCost, long operationsCount,
                     long comparisonsCount, long unionsCount, double executionTimeMs) {
        this.mstEdges = mstEdges;
        this.totalCost = totalCost;
        this.operationsCount = operationsCount;
        this.comparisonsCount = comparisonsCount;
        this.unionsCount = unionsCount;
        this.executionTimeMs = executionTimeMs;
    }
}
