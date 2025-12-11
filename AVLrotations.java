/**
 * Performs a right rotation at the given node.
 *
 * Before:       After:
 *     z           y
 *    / \         / \
 *   y   C  -->  A   z
 *  / \             / \
 * A   B           B   C
 *
 * @param z The root of the subtree to rotate
 * @return The new root of the rotated subtree (y)
 */
private Node<T> rotateRight(Node<T> z) {
    // Save references to nodes that will move
    Node<T> y = z.left;
    Node<T> B = y.right;

    // Perform rotation
    y.right = z;
    z.left = B;

    // Update heights (order matters: z first, then y)
    updateHeight(z);  // z is now lower, update it first
    updateHeight(y);  // y is now higher, update it second

    // Return new root of this subtree
    return y;
}


/**
 * Performs a left rotation at the given node.
 *
 * Before:       After:
 *   z             y
 *  / \           / \
 * A   y   -->   z   C
 *    / \       / \
 *   B   C     A   B
 *
 * @param z The root of the subtree to rotate
 * @return The new root of the rotated subtree (y)
 */
private Node<T> rotateLeft(Node<T> z) {
    // Save references to nodes that will move
    Node<T> y = z.right;
    Node<T> B = y.left;

    // Perform rotation
    y.left = z;
    z.right = B;

    // Update heights (order matters: z first, then y)
    updateHeight(z);  // z is now lower, update it first
    updateHeight(y);  // y is now higher, update it second

    // Return new root of this subtree
    return y;
}

private Node<T> rebalance(Node<T> node, int bf) {
    if (bf > 1) {  // Left-heavy
        if (balanceFactor(node.left) < 0) {
            node.left = rotateLeft(node.left);  // LR case
        }
        return rotateRight(node);  // LL case
    }

    if (bf < -1) {  // Right-heavy
        if (balanceFactor(node.right) > 0) {
            node.right = rotateRight(node.right);  // RL case
        }
        return rotateLeft(node);  // RR case
    }

    return node;
}
