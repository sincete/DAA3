#  DAA Assignment 3 — Minimum Spanning Tree Comparison
**Project Name:** DAA3  
**Author:** Temirlan Turar 
**Language:** Java (Maven project)

---

## Project Overview

This project implements and compares two classical algorithms for finding the **Minimum Spanning Tree (MST)** in a connected, undirected, weighted graph:

- **Kruskal’s Algorithm**
- **Prim’s Algorithm**

Both algorithms are evaluated for:
- **Total MST cost**
- **Execution time (ms)**
- **Number of key operations (comparisons, unions, etc.)**

---

##  Features Implemented

✅ Load multiple graph datasets from a JSON file (`assign_3_input.json`)  
✅ Automatically execute both algorithms for each dataset  
✅ Compare results for correctness and performance  
✅ Record all outputs into:
- `output.json` — detailed algorithm results
- `output.csv` — summary comparison table  
  ✅ Count operations and measure execution time  
  ✅ Fully working Maven build (`BUILD SUCCESS`)

---

##  Algorithms Used

### 1. **Kruskal’s Algorithm**
- Sorts all edges by weight
- Adds edges to MST if they do not form a cycle (using Union-Find)
- Complexity: **O(E log E)**

### 2. **Prim’s Algorithm**
- Builds MST by expanding from a starting vertex using a priority queue
- Always adds the smallest edge that connects new vertex
- Complexity: **O(E log V)**

---

##  Input & Output Files

###  Input: `assign_3_input.json`
Contains multiple datasets of graphs with different sizes and densities:
- Small (4–6 vertices)
- Medium (10–15 vertices)
- Large (20–30+ vertices)

Example:
```json
{
  "id": 1,
  "nodes": ["A", "B", "C", "D"],
  "edges": [
    {"from": "A", "to": "B", "weight": 1},
    {"from": "B", "to": "C", "weight": 2},
    {"from": "A", "to": "C", "weight": 3}
  ]
}
