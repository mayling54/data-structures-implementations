List<Integer>[] adj = new ArrayList[V];
for (int i = 0; i < V; i++) {
    adj[i] = new ArrayList<>();
}
void bfs(List<Integer>[] adj, int start) {
    int V = adj.length;
    boolean[] visited = new boolean[V];
    Queue<Integer> queue = new LinkedList<>();

    // Mark start vertex as visited and enqueue it
    visited[start] = true;
    queue.add(start);

    while (!queue.isEmpty()) {
        // Dequeue a vertex and process it
        int current = queue.remove();
        System.out.println("Visiting vertex: " + current);

        // Explore all neighbors of current vertex
        for (int neighbor : adj[current]) {
            if (!visited[neighbor]) {
                visited[neighbor] = true;
                queue.add(neighbor);
            }
        }
    }
}
/*
Time Complexity: O(V + E)
Space Complexity: O(V + E)
*/

void bfsShortestPath(List<Integer>[] adj, int source) {
    int V = adj.length;
    boolean[] visited = new boolean[V];
    int[] distance = new int[V];
    int[] previous = new int[V];
    Queue<Integer> queue = new LinkedList<>();

    // Initialize arrays
    for (int i = 0; i < V; i++) {
        distance[i] = -1;  // -1 indicates unreachable
        previous[i] = -1;  // -1 indicates no previous vertex
    }

    // Mark source as visited and enqueue it
    visited[source] = true;
    distance[source] = 0;
    // source has no previous vertex so previous[source] stays -1
    queue.add(source);

    while (!queue.isEmpty()) {
        int current = queue.remove();

        // Explore all neighbors of current vertex
        for (int neighbor : adj[current]) {
            if (!visited[neighbor]) {
                visited[neighbor] = true;
                distance[neighbor] = distance[current] + 1;
                previous[neighbor] = current;
                queue.add(neighbor);
            }
        }
    }

    // Print results
    for (int v = 0; v < V; v++) {
        System.out.println("Vertex " + v +
            ": distance = " + distance[v] +
            ", previous = " + previous[v]);
    }
}

void bfsToTarget(List<Integer>[] adj, int source, int target) {
    // ... initialization code same as before ...

    while (!queue.isEmpty()) {
        int current = queue.remove();

        // Found the target? Stop searching.
        if (current == target) {
            break;
        }

        for (int neighbor : adj[current]) {
            if (!visited[neighbor]) {
                visited[neighbor] = true;
                distance[neighbor] = distance[current] + 1;
                previous[neighbor] = current;
                queue.add(neighbor);
            }
        }
    }

    // Check if target was reached
    if (distance[target] == -1) {
        System.out.println("No path from " + source + " to " + target);
    } else {
        System.out.println("Shortest distance: " + distance[target]);
    }
}

List<Integer> reconstructPath(int source, int target, int[] previous) {
    // Check if target is reachable
    if (previous[target] == -1 && target != source) {
        return null;  // No path exists
    }

    Stack<Integer> stack = new Stack<>();
    int current = target;

    // Trace backward from target to source, pushing onto stack
    while (current != -1) {
        stack.push(current);
        current = previous[current];
    }

    // Pop from stack to get source → target order
    List<Integer> path = new ArrayList<>();
    while (!stack.isEmpty()) {
        path.add(stack.pop());
    }

    return path;
}
