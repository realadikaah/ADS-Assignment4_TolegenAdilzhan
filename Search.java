import java.util.*;

public abstract class Search<V> {
    protected Vertex<V> start;
    protected Map<Vertex<V>, Vertex<V>> edgeTo = new HashMap<>();
    protected Set<Vertex<V>> visited = new HashSet<>();

    public Search(Vertex<V> start) {
        this.start = start;
    }

    public boolean hasPathTo(Vertex<V> dest) {
        return visited.contains(dest);
    }

    public List<Vertex<V>> pathTo(Vertex<V> dest) {
        if (!hasPathTo(dest)) return null;

        LinkedList<Vertex<V>> path = new LinkedList<>();
        for (Vertex<V> v = dest; !v.equals(start); v = edgeTo.get(v)) {
            path.addFirst(v);
        }
        path.addFirst(start);
        return path;
    }
}