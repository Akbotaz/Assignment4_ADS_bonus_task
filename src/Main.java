public class Main {

    public static void main(String[] args) {

        Graph g = new Graph();

        for (int i = 0; i < 10; i++) {

            g.addVertex(new Vertex(i));
        }

        g.addEdge(0, 1, 4);
        g.addEdge(0, 2, 2);
        g.addEdge(1, 3, 5);
        g.addEdge(1, 4, 1);
        g.addEdge(2, 5, 8);
        g.addEdge(2, 6, 10);
        g.addEdge(3, 7, 2);
        g.addEdge(4, 8, 3);
        g.addEdge(5, 9, 6);

        System.out.println("Graph:");

        g.printGraph();

        System.out.println();

        Experiment e = new Experiment();

        e.runTraversals(g);

        e.runMultipleTests();

        e.printResults();
    }
}