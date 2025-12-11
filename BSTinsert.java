//iterative implementation
public static Node insert(Node root, int value) {
    Node newNode = new Node(value);

    // Special case: empty tree
    if (root == null) {
        return newNode;  // New node becomes the root
    }

    Node current = root;
    Node parent = null;

    // Traverse to find insertion position
    while (current != null) {
        parent = current;  // Track parent before moving

        if (value < current.data) {
            current = current.left;
        } else {
            current = current.right;
        }
    }

    // Now parent points to the node where we insert
    if (value < parent.data) {
        parent.left = newNode;
    } else {
        parent.right = newNode;
    }

    return root;  // Return original root
}

//recursive implementation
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

    // Public method: client calls this
    public void insert(T value) {
        root = insert(root, value);
    }

    // Private recursive helper (overloaded)
    private Node<T> insert(Node<T> node, T value) {
        // Base case: found the insertion point
        if (node == null) {
            return new Node<>(value);
        }

        int comparison = value.compareTo(node.data);

        // Recursive case: insert into appropriate subtree
        if (comparison < 0) {
            node.left = insert(node.left, value);
        } else if (comparison > 0) {
            node.right = insert(node.right, value);
        }
        // If comparison == 0, it's a duplicate; we ignore it

        // Return the (unchanged) node as the root of this subtree
        return node;
    }
}
