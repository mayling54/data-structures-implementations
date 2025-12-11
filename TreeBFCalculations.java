public class BinarySearchTree<T extends Comparable<T>> {
    private Node<T> root;

    private static class Node<T> {
        T data;
        Node<T> left;
        Node<T> right;

        Node(T data) {
            this.data = data;
        }
    }

    // ... existing methods ...

    /**
     * Checks if the tree is height-balanced.
     * @return true if every node has |balance factor| <= 1
     */
    public boolean isBalanced() {
        return isBalancedOptimized(root) != -1;
    }

    /**
     * Optimized balance checking that computes height and checks balance
     * in a single pass.
     * @param node the root of the subtree
     * @return the height if balanced, -1 if unbalanced
     */
    private int isBalancedOptimized(Node<T> node) {
        // Base case: empty tree is balanced with height 0
        if (node == null) {
            return 0;
        }

        // Recursively check left subtree
        int leftHeight = isBalancedOptimized(node.left);
        if (leftHeight == -1) {
            return -1;  // Left subtree is unbalanced, propagate
        }

        // Recursively check right subtree
        int rightHeight = isBalancedOptimized(node.right);
        if (rightHeight == -1) {
            return -1;  // Right subtree is unbalanced, propagate
        }

        // Check balance at this node
        int balanceFactor = leftHeight - rightHeight;
        if (Math.abs(balanceFactor) > 1) {
            return -1;  // This node violates balance property
        }

        // Balanced: return height
        return 1 + Math.max(leftHeight, rightHeight);
    }
}
