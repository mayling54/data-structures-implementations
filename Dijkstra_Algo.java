class Edge {
    int destination;
    int weight;

    Edge(int destination, int weight) {
        this.destination = destination;
        this.weight = weight;
    }
}
void dijkstra(List<Edge>[] adj, int source) {
    int V = adj.length;
    int[] distance = new int[V];
    int[] previous = new int[V];
    boolean[] finalized = new boolean[V];

    // Initialize arrays
    for (int i = 0; i < V; i++) {
        distance[i] = Integer.MAX_VALUE;  // infinity
        previous[i] = -1;
        finalized[i] = false;
    }

    // Distance to source is 0
    distance[source] = 0;

    // Process all vertices
    for (int count = 0; count < V; count++) {
        // Find unfinalized vertex with minimum distance
        int u = findMinDistance(distance, finalized);

        // If no reachable unfinalized vertex remains, we're done
        if (u == -1) {
            break;
        }

        // Finalize this vertex
        finalized[u] = true;

        // Relax all edges from u
        for (Edge edge : adj[u]) {
            int v = edge.destination;
            int weight = edge.weight;

            // If we found a shorter path to v through u, update it
            if (!finalized[v] &&
                distance[u] != Integer.MAX_VALUE &&
                distance[u] + weight < distance[v]) {
                distance[v] = distance[u] + weight;
                previous[v] = u;
            }
        }
    }

    // Print results
    printResults(source, distance, previous);
}

// Helper method: find unfinalized vertex with minimum distance
int findMinDistance(int[] distance, boolean[] finalized) {
    int min = Integer.MAX_VALUE;
    int minIndex = -1;

    for (int v = 0; v < distance.length; v++) {
        if (!finalized[v] && distance[v] < min) {
            min = distance[v];
            minIndex = v;
        }
    }

    return minIndex;
}

void printResults(int source, int[] distance, int[] previous) {
    System.out.println("Shortest paths from vertex " + source + ":");
    for (int v = 0; v < distance.length; v++) {
        if (distance[v] == Integer.MAX_VALUE) {
            System.out.println("Vertex " + v + ": unreachable");
        } else {
            System.out.println("Vertex " + v +
                ": distance = " + distance[v] +
                ", previous = " + previous[v]);
        }
    }
}

//optimizaed with priority queue
void dijkstraPQ(List<Edge>[] adj, int source) {
    int V = adj.length;
    int[] distance = new int[V];
    int[] previous = new int[V];
    boolean[] finalized = new boolean[V];

    // Initialize
    for (int i = 0; i < V; i++) {
        distance[i] = Integer.MAX_VALUE;
        previous[i] = -1;
        finalized[i] = false;
    }
    distance[source] = 0;

    // Priority queue: [vertex, distance]
    PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
    pq.offer(new int[]{source, 0});

    while (!pq.isEmpty()) {
        int[] current = pq.poll();
        int u = current[0];

        // Skip if already finalized
        if (finalized[u]) continue;

        finalized[u] = true;

        // Relax edges
        for (Edge edge : adj[u]) {
            int v = edge.destination;
            int weight = edge.weight;

            if (!finalized[v] &&
                distance[u] + weight < distance[v]) {
                distance[v] = distance[u] + weight;
                previous[v] = u;
                pq.offer(new int[]{v, distance[v]});
            }
        }
    }
}
