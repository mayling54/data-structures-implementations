import java.util.*;

class Edge {
    int destination;
    int weight;
    Edge(int dest, int w) {
        this.destination = dest;
        this.weight = w;
    }
}

public class PrimMST {

    // 返回 parent 数组；你也可以顺便返回 totalWeight
    public static int prim(List<Edge>[] adj, int source) {
        int V = adj.length;

        int[] key = new int[V];        // 把点接入 MST 的最小代价（边权）
        int[] parent = new int[V];     // MST 里的父节点
        boolean[] inMST = new boolean[V];

        Arrays.fill(key, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        key[source] = 0;

        // PQ 里存 [vertex, key]
        PriorityQueue<int[]> pq =
                new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));

        pq.offer(new int[]{source, 0});

        int totalWeight = 0;

        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int u = current[0];

            // 已经在 MST 里就跳过（lazy deletion）
            if (inMST[u]) continue;

            inMST[u] = true;
            totalWeight += current[1]; // current[1] 就是 key[u]

            // 遍历 u 的邻居
            for (Edge edge : adj[u]) {
                int v = edge.destination;
                int w = edge.weight;

                // 如果 v 不在 MST，且通过 u 连接更便宜，就更新
                if (!inMST[v] && w < key[v]) {
                    key[v] = w;
                    parent[v] = u;
                    pq.offer(new int[]{v, key[v]});
                }
            }
        }

        // 想看 MST 结构的话可以遍历 parent：
        // for (int v = 0; v < V; v++) {
        //     if (parent[v] != -1) {
        //         System.out.println(parent[v] + " - " + v + " (weight " + key[v] + ")");
        //     }
        // }

        return totalWeight;
    }
}
