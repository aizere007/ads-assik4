public class Main {

    public static void main(String[] args) {

        WeightedGraph<String> graph =
                new WeightedGraph<>();

        Vertex<String> a = new Vertex<>("A");
        Vertex<String> b = new Vertex<>("B");
        Vertex<String> c = new Vertex<>("C");
        Vertex<String> d = new Vertex<>("D");
        Vertex<String> e = new Vertex<>("E");

        graph.addVertex(a);
        graph.addVertex(b);
        graph.addVertex(c);
        graph.addVertex(d);
        graph.addVertex(e);

        graph.addEdge(a, b, 4);
        graph.addEdge(a, c, 2);
        graph.addEdge(b, d, 5);
        graph.addEdge(c, d, 1);
        graph.addEdge(d, e, 3);

        BreadthFirstSearch<String> bfs =
                new BreadthFirstSearch<>(graph, a);

        bfs.search();

        System.out.println();

        DijkstraSearch<String> dijkstra =
                new DijkstraSearch<>(graph, a);

        dijkstra.search();
    }
}