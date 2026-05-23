public class Experiment {

    public void runTraversals(Graph g) {

        System.out.println("BFS:");

        long start1 = System.nanoTime();

        g.bfs(0);

        long end1 = System.nanoTime();

        System.out.println(
                "BFS Time: "
                        + (end1 - start1)
        );

        System.out.println();

        System.out.println("DFS:");

        long start2 = System.nanoTime();

        g.dfs(0);

        long end2 = System.nanoTime();

        System.out.println(
                "DFS Time: "
                        + (end2 - start2)
        );

        System.out.println();

        System.out.println("Dijkstra:");

        long start3 = System.nanoTime();

        g.dijkstra(0);

        long end3 = System.nanoTime();

        System.out.println(
                "Dijkstra Time: "
                        + (end3 - start3)
        );

        System.out.println();
    }

    public void runMultipleTests() {

        testGraph(10);

        testGraph(30);

        testGraph(100);
    }

    public void testGraph(int size) {

        Graph g = new Graph();

        for (int i = 0; i < size; i++) {

            g.addVertex(new Vertex(i));
        }

        for (int i = 0; i < size - 1; i++) {

            g.addEdge(i, i + 1, i + 2);
        }

        System.out.println(
                "Graph Size: " + size
        );

        long start1 = System.nanoTime();

        g.bfs(0);

        long end1 = System.nanoTime();

        long start2 = System.nanoTime();

        g.dfs(0);

        long end2 = System.nanoTime();

        long start3 = System.nanoTime();

        g.dijkstra(0);

        long end3 = System.nanoTime();

        System.out.println(
                "BFS Time: "
                        + (end1 - start1)
        );

        System.out.println(
                "DFS Time: "
                        + (end2 - start2)
        );

        System.out.println(
                "Dijkstra Time: "
                        + (end3 - start3)
        );

        System.out.println(
                "-------------------"
        );
    }

    public void printResults() {

        System.out.println("Done");
    }
}