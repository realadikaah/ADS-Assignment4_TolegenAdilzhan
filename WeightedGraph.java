import java.util.HashMap;
import java.util.Map;

public class WeightedGraph<V> {
    private Map<Vertex<V>, Boolean> map = new HashMap<>();

    public void addVertex(Vertex<V> vertex) {
        map.put(vertex, false);
    }

    public void addEdge(Vertex<V> source, Vertex<V> dest, double weight) {
        source.addAdjacentVertex(dest, weight);
        dest.addAdjacentVertex(source, weight); // убираем эту строку если граф направленный
    }

    public Map<Vertex<V>, Boolean> getVertices() {
        return map;
    }
}