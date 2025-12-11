private Node<T> insert(Node<T> node, T value) {
    // Phase 1: Standard BST insertion (base case + recursive descent)
    if (node == null) {
        return new Node<>(value);
    }

    if (value.compareTo(node.data) < 0) {
        node.left = insert(node.left, value);
    } else if (value.compareTo(node.data) > 0) {
        node.right = insert(node.right, value);
    } else {
        return node;  // Duplicate, no insertion
    }

    // Phase 2: Rebalancing (during recursive unwinding)
    updateHeight(node);           // Update this node's height
    int balance = balanceFactor(node);  // Check for violation

    if (balance > 1 || balance < -1) {
        node = rebalance(node, balance);  // Apply rotation if needed
    }

    return node;
}
