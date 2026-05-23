# Assignment 4 – Graph Traversal and Representation System

## Project Overview

This project demonstrates graph representation and graph traversal algorithms using Java.

A graph consists of:

* Vertices (nodes)
* Edges (connections between nodes)

The graph in this project is implemented using an adjacency list representation.

The graph also supports weighted edges for Dijkstra’s Algorithm.

Three graph algorithms were implemented:

* Breadth-First Search (BFS)
* Depth-First Search (DFS)
* Dijkstra’s Algorithm

The program creates graphs of different sizes and compares the execution time of BFS, DFS, and Dijkstra’s Algorithm.

---

# Graph Structure

The graph is represented using an adjacency list.

Example:

0 -> [1, 2]
1 -> [0, 3, 4]

This means:

* Vertex 0 is connected to vertices 1 and 2
* Vertex 1 is connected to vertices 0, 3, and 4

Weighted edges are also supported.

Example:

0 -> 1 (4)
0 -> 2 (2)

This means:

* Edge from 0 to 1 has weight 4
* Edge from 0 to 2 has weight 2

---

# Class Descriptions

## Vertex Class

The Vertex class represents a graph vertex.

Fields:

* id — unique vertex identifier

Methods:

* Constructor
* getId()
* toString()

---

## Edge Class

The Edge class represents a connection between two vertices.

Fields:

* source
* destination
* weight

Methods:

* Constructor
* Getters
* toString()

---

## Graph Class

The Graph class stores the graph using an adjacency list.

Methods:

* addVertex(Vertex v)
* addEdge(int from, int to, int weight)
* printGraph()
* bfs(int start)
* dfs(int start)
* dijkstra(int start)

The graph is undirected because edges are added in both directions.

---

## Experiment Class

The Experiment class runs BFS, DFS, and Dijkstra traversals and measures execution time using System.nanoTime().

Methods:

* runTraversals(Graph g)
* runMultipleTests()
* testGraph(int size)
* printResults()

---

# BFS Algorithm

Breadth-First Search (BFS) visits vertices level by level.

Steps:

1. Start from the first vertex
2. Add it to the queue
3. Visit all neighbor vertices
4. Continue until the queue becomes empty

Data Structure Used:

* Queue

Use Cases:

* Shortest path
* GPS systems
* Social networks

Time Complexity:
O(V + E)

Where:

* V = number of vertices
* E = number of edges

---

# DFS Algorithm

Depth-First Search (DFS) visits vertices as deep as possible before returning back.

Steps:

1. Start from the first vertex
2. Visit one neighbor
3. Continue deeper
4. Backtrack when no unvisited neighbors remain

Data Structure Used:

* Recursion / Stack

Use Cases:

* Maze solving
* Cycle detection
* Topological sorting

Time Complexity:
O(V + E)

---

# Dijkstra Algorithm

Dijkstra’s Algorithm finds the shortest path from a starting vertex to all other vertices in a weighted graph.

Steps:

1. Start from the selected vertex
2. Set the starting distance to 0
3. Set all other distances to infinity
4. Choose the unvisited vertex with the smallest distance
5. Update distances of neighbor vertices
6. Repeat until all vertices are visited

Data Structures Used:

* Arrays
* Weighted adjacency list

Use Cases:

* GPS navigation
* Network routing
* Shortest path problems

Time Complexity:
O(V²)

Where:

* V = number of vertices

---

# Experimental Results

## Execution Time Comparison
| Graph Size | BFS Time (ns) | DFS Time (ns) | Dijkstra Time (ns) |
| ---------- | ------------- | ------------- | ------------------ |
| 10 | 120300 | 100200 | 130000 |
| 30 | 755100 | 427200 | 1230000 |
| 100 | 853300 | 1188300 | 2473400 |

Note:
Execution times may vary on different computers.

---

# Observations

* As graph size increases, traversal time also increases.
* BFS and DFS both follow O(V + E) complexity.
* BFS visits vertices level by level.
* DFS goes deeply into the graph before backtracking.
* DFS was faster for small graphs in some experiments.
* BFS can be better for finding shortest paths.
* Dijkstra’s Algorithm finds the shortest path in weighted graphs.
* Weighted edges affect shortest path calculations.
* Dijkstra performs additional calculations compared to BFS and DFS.

---

# BFS vs DFS

## BFS

Advantages:

* Finds shortest path
* Good for level-by-level traversal

Disadvantages:

* Uses more memory

## DFS

Advantages:

* Simple implementation
* Uses recursion

Disadvantages:

* Does not always find shortest path
* Can go very deep in large graphs

---

# Screenshots


![1](../docs/screenshots/screen1.png)


![2](../docs/screenshots/screen2.png)


![3](../docs/screenshots/screen3.png)
---

# Reflection

In this assignment, I learned how BFS and DFS work and how graphs can be represented using adjacency lists. I understood the difference between these algorithms and how they traverse vertices in different ways.
The most difficult part was implementing DFS recursion and understanding graph traversal step by step. I also learned how Dijkstra’s Algorithm works with weighted graphs and finds the shortest path.
---
```
