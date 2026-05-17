import java.util.*;
public class Graph {
    private HashMap<Integer, ArrayList<Integer>> adjList;
    public Graph() {
        adjList = new HashMap<>();
    }
    public void addVertex(Vertex v) {
        adjList.put(v.getId(), new ArrayList<>());
    }
    public void addEdge(int from, int to) {
        adjList.get(from).add(to);
        adjList.get(to).add(from);
    }
    public void printGraph() {
        for (int i : adjList.keySet()) {
            System.out.println(i + " -> " + adjList.get(i));
        }
    }
    public void bfs(int start) {
        boolean[] visited = new boolean[1000];
        Queue<Integer> queue = new LinkedList<>();
        visited[start] = true;
        queue.add(start);
        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.print(current + " ");
            for (int neighbor : adjList.get(current)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }
        System.out.println();
    }
    public void dfs(int start) {
        boolean[] visited = new boolean[1000];
        dfsHelper(start, visited);
        System.out.println();
    }
    public void dfsHelper(int current, boolean[] visited) {
        visited[current] = true;
        System.out.print(current + " ");
        for (int neighbor : adjList.get(current)) {
            if (!visited[neighbor]) {
                dfsHelper(neighbor, visited);
            }
        }
    }
}
