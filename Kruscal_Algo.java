import java.util.*;

class Edge<T> {
    T u;
    T v;
    int weight;

    public Edge(T u, T v, int weight) {
        this.u = u;
        this.v = v;
        this.weight = weight;
    }
}

class UnionFind<T> {
    private Map<T, T> parent = new HashMap<>();
    private Map<T, Integer> rank = new HashMap<>();

    // 初始化：每个点是一个独立的集合
    public void makeSet(Collection<T> vertices) {
        for (T v : vertices) {
            parent.put(v, v);
            rank.put(v, 0);
        }
    }

    // 带路径压缩的 find
    public T find(T x) {
        T p = parent.get(x);
        if (!p.equals(x)) {
            parent.put(x, find(p));
        }
        return parent.get(x);
    }

    // 按 rank 合并
    public void union(T x, T y) {
        T rootX = find(x);
        T rootY = find(y);
        if (rootX.equals(rootY)) return;  // 已经在同一集合

        int rankX = rank.get(rootX);
        int rankY = rank.get(rootY);

        if (rankX < rankY) {
            parent.put(rootX, rootY);
        } else if (rankX > rankY) {
            parent.put(rootY, rootX);
        } else {
            parent.put(rootY, rootX);
            rank.put(rootX, rankX + 1);
        }
    }

    public boolean isConnected(T x, T y) {
        return find(x).equals(find(y));
    }
}

// 输入：顶点集合 vertices，边集合 edges
// 输出：MST 中的边（如果图是连通的）
public class KruskalMST {

    public static <T> List<Edge<T>> kruskalMST(Collection<T> vertices,
                                               List<Edge<T>> edges) {
        List<Edge<T>> mst = new ArrayList<>();

        // 1. 按边权从小到大排序
        edges.sort(Comparator.comparingInt(e -> e.weight));

        // 2. 初始化并查集
        UnionFind<T> uf = new UnionFind<>();
        uf.makeSet(vertices);

        // 3. 遍历所有边，按权从小到大尝试加入 MST
        for (Edge<T> edge : edges) {
            T u = edge.u;
            T v = edge.v;

            // 如果 u 和 v 目前不在同一个集合，就可以加这条边
            if (!uf.isConnected(u, v)) {
                uf.union(u, v);
                mst.add(edge);
            }
        }

        return mst;
    }
}
