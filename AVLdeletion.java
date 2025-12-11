private Node<T> delete(Node<T> node, T value) {
    // Phase 1: Standard BST deletion
    if (node == null) {
        return null;  // Value not found
    }

    // Navigate to the node to delete
    if (value.compareTo(node.data) < 0) {
        node.left = delete(node.left, value);
    } else if (value.compareTo(node.data) > 0) {
        node.right = delete(node.right, value);
    } else {
        // Found the node to delete - handle three cases

        // Case 1: Leaf node (no children)
        if (node.left == null && node.right == null) {
            return null;
        }

        // Case 2: One child
        if (node.left == null) {
            return node.right;  // Has only right child
        }
        if (node.right == null) {
            return node.left;   // Has only left child
        }

        // Case 3: Two children
        // Find successor (leftmost node in right subtree)
        Node<T> successor = findMin(node.right);

        // Replace this node's data with successor's data
        node.data = successor.data;

        // Delete the successor from right subtree
        node.right = delete(node.right, successor.data);
    }

    // Phase 2: Rebalancing (during recursive unwinding)
    updateHeight(node);
    int bf = balanceFactor(node);

    // Check for violation and rebalance
    if (bf > 1 || bf < -1) {
        node = rebalance(node, bf);
    }

    return node;
}

private Node<T> findMin(Node<T> node) {
    while (node.left != null) {
        node = node.left;
    }
    return node;
}
