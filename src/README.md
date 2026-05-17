# Assignment 4 – Graph Traversal and Representation System

## Project Overview

This project demonstrates graph representation and graph traversal algorithms using Java.

A graph consists of:

* Vertices (nodes)
* Edges (connections between nodes)

The graph in this project is implemented using an adjacency list representation.

Two graph traversal algorithms were implemented:

* Breadth-First Search (BFS)
* Depth-First Search (DFS)

The program creates graphs of different sizes and compares the execution time of BFS and DFS.

---

# Graph Structure

The graph is represented using an adjacency list.

Example:
0 -> [1, 2]
1 -> [0, 3, 4]

This means:

* Vertex 0 is connected to vertices 1 and 2
* Vertex 1 is connected to vertices 0, 3, and 4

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

Methods:

* Constructor
* Getters
* toString()

---

## Graph Class

The Graph class stores the graph using an adjacency list.

Methods:

* addVertex(Vertex v)
* addEdge(int from, int to)
* printGraph()
* bfs(int start)
* dfs(int start)

The graph is undirected because edges are added in both directions.

---

## Experiment Class

The Experiment class runs BFS and DFS traversals and measures execution time using System.nanoTime().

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

# Experimental Results

## Execution Time Comparison

| Graph Size | BFS Time (ns)   | DFS Time (ns)   |
| ---------- | --------------- | --------------- |
| 10         | 233500          | 217700          |
| 30         | 779700          | 1834000         |
| 100        | Add your result | Add your result |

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
Include screenshots of:

* Graph structure output
* BFS traversal output
* DFS traversal output
* Execution time results

---

# Reflection

In this assignment, I learned how graph traversal algorithms work and how graphs can be represented using adjacency lists. I understood the difference between BFS and DFS and how they visit vertices differently.

The main challenge was understanding how traversal works step by step and implementing recursion in DFS. I also learned how to measure algorithm performance using System.nanoTime().

---

