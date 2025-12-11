List<Integer>[] adj = new ArrayList[V];
for (int i = 0; i < V; i++) {
    adj[i] = new ArrayList<>();
}
//recursive implementation
void dfs(List<Integer>[] adj, int start) {
    int V = adj.length;
    boolean[] visited = new boolean[V];
    dfsHelper(adj, start, visited);
}

void dfsHelper(List<Integer>[] adj, int v, boolean[] visited) {
    // Mark current vertex as visited
    visited[v] = true;
    System.out.println("Visiting vertex: " + v);

    // Recursively visit all unvisited neighbors
    for (int neighbor : adj[v]) {
        if (!visited[neighbor]) {
            dfsHelper(adj, neighbor, visited);
        }
    }
}

//iterative implementation
void dfs(List<Integer>[] adj, int start) {
    int V = adj.length;
    boolean[] visited = new boolean[V];
    Stack<Integer> stack = new Stack<>();

    // Mark start vertex as visited and push it
    visited[start] = true;
    stack.push(start);

    while (!stack.isEmpty()) {
        // Pop a vertex and process it
        int current = stack.pop();
        System.out.println("Visiting vertex: " + current);

        // Push all unvisited neighbors onto stack
        for (int neighbor : adj[current]) {
            if (!visited[neighbor]) {
                visited[neighbor] = true;
                stack.push(neighbor);
            }
        }
    }
}
// Time Complexity: O(V + E) 
// Space Complexity：O(V + E) 