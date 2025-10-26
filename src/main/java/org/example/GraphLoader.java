package org.example;

import com.google.gson.Gson;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class GraphLoader {
    public static List<Graph> loadGraphs(String filePath) {
        try (FileReader reader = new FileReader(filePath)) {
            Gson gson = new Gson();
            GraphWrapper wrapper = gson.fromJson(reader, GraphWrapper.class);
            if (wrapper.graphs == null || wrapper.graphs.length == 0) {
                System.out.println("No graphs found in file.");
                return Collections.emptyList();
            }
            return Arrays.asList(wrapper.graphs);
        } catch (IOException e) {
            System.out.println("Error loading file: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    private static class GraphWrapper {
        Graph[] graphs;
    }
}
