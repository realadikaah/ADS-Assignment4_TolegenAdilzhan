import java.util.*;

public class DijkstraSearch<V> extends Search<V> {
    private Map<Vertex<V>, Double> distTo = new HashMap<>();

    public DijkstraSearch(Vertex<V> start) {
        super(start);
        dijkstra(start);
    }

    private void dijkstra(Vertex<V> start) {
        // Очередь с приоритетом: сначала вершина с меньшим расстоянием
        PriorityQueue<Vertex<V>> pq = new PriorityQueue<>(
                Comparator.comparingDouble(v -> distTo.getOrDefault(v, Double.MAX_VALUE))
        );

        distTo.put(start, 0.0);
        pq.add(start);

        while (!pq.isEmpty()) {
            Vertex<V> current = pq.poll();
            visited.add(current);

            for (Map.Entry<Vertex<V>, Double> entry : current.getAdjacentVertices().entrySet()) {
                Vertex<V> neighbor = entry.getKey();
                double newDist = distTo.getOrDefault(current, Double.MAX_VALUE) + entry.getValue();

                if (newDist < distTo.getOrDefault(neighbor, Double.MAX_VALUE)) {
                    distTo.put(neighbor, newDist);
                    edgeTo.put(neighbor, current);
                    pq.add(neighbor);
                }
            }
        }
    }

    public double distanceTo(Vertex<V> dest) {
        return distTo.getOrDefault(dest, Double.MAX_VALUE);
    }
}