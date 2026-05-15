import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Создаём вершины
        Vertex<String> almaty   = new Vertex<>("Almaty");
        Vertex<String> astana   = new Vertex<>("Astana");
        Vertex<String> shymkent = new Vertex<>("Shymkent");
        Vertex<String> karaganda = new Vertex<>("Karaganda");
        Vertex<String> aktobe   = new Vertex<>("Aktobe");

        // Создаём граф и добавляем вершины
        WeightedGraph<String> graph = new WeightedGraph<>();
        graph.addVertex(almaty);
        graph.addVertex(astana);
        graph.addVertex(shymkent);
        graph.addVertex(karaganda);
        graph.addVertex(aktobe);

        // Добавляем рёбра (расстояния в км)
        graph.addEdge(almaty,    shymkent,  700);
        graph.addEdge(almaty,    karaganda, 1400);
        graph.addEdge(shymkent,  astana,    2500);
        graph.addEdge(karaganda, astana,    900);
        graph.addEdge(astana,    aktobe,    1400);

        System.out.println("=== BFS от Almaty до Astana ===");
        BreadthFirstSearch<String> bfs = new BreadthFirstSearch<>(almaty);
        List<Vertex<String>> bfsPath = bfs.pathTo(astana);
        System.out.println(bfsPath);

        System.out.println("\n=== Dijkstra от Almaty до Astana ===");
        DijkstraSearch<String> dijkstra = new DijkstraSearch<>(almaty);
        List<Vertex<String>> dijkstraPath = dijkstra.pathTo(astana);
        System.out.println(dijkstraPath);
        System.out.println("distance: " + dijkstra.distanceTo(astana) + " km");
    }
}