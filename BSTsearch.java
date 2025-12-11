//iterative
public static boolean search(Node root, int target) {
    Node current = root;

    while (current != null) {
        if (target == current.data) {
            return true;  // Found it!
        } else if (target < current.data) {
            current = current.left;  // Go left
        } else {
            current = current.right;  // Go right
        }
    }

    return false;  // Reached null, not found
}
//recursive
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

    // Public method: clean API
    public boolean contains(T value) {
        return containsHelper(root, value);
    }

    // Private recursive helper
    private boolean containsHelper(Node<T> node, T value) {
        // Base case 1: empty tree, value not found
        if (node == null) {
            return false;
        }

        int comparison = value.compareTo(node.data);

        // Base case 2: found the value
        if (comparison == 0) {
            return true;
        }

        // Recursive case 1: search left subtree
        if (comparison < 0) {
            return containsHelper(node.left, value);
        }

        // Recursive case 2: search right subtree
        return containsHelper(node.right, value);
    }
}

