//iterative implement


// Find the minimum value in a subtree
public static Node findMin(Node node) {
    if (node == null) {
        return null;
    }

    while (node.left != null) {
        node = node.left;
    }

    return node;
}

// Find the parent of the minimum node in a subtree
// Returns null if the minimum is the root of the subtree
public static Node findMinParent(Node node) {
    if (node == null || node.left == null) {
        return null;  // No left child, so no parent of min
    }

    Node parent = node;
    Node current = node.left;

    while (current.left != null) {
        parent = current;
        current = current.left;
    }

    return parent;
}

public static Node delete(Node root, int value) {
    // Case: empty tree
    if (root == null) {
        return null;
    }

    // Special case: deleting the root
    if (root.data == value) {
        return deleteRoot(root);
    }

    // Search for the node and track parent
    Node current = root;
    Node parent = null;

    while (current != null && current.data != value) {
        parent = current;
        if (value < current.data) {
            current = current.left;
        } else {
            current = current.right;
        }
    }

    // Node not found
    if (current == null) {
        return root;
    }

    // Now we have: current = node to delete, parent = its parent

    // Case 1: Leaf node (no children)
    if (current.left == null && current.right == null) {
        if (parent.left == current) {
            parent.left = null;
        } else {
            parent.right = null;
        }
    }
    // Case 2a: Only right child
    else if (current.left == null) {
        if (parent.left == current) {
            parent.left = current.right;
        } else {
            parent.right = current.right;
        }
    }
    // Case 2b: Only left child
    else if (current.right == null) {
        if (parent.left == current) {
            parent.left = current.left;
        } else {
            parent.right = current.left;
        }
    }
    // Case 3: Two children
    else {
        // Find successor (minimum in right subtree)
        Node successor = findMin(current.right);

        // Replace current's value with successor's value
        current.data = successor.data;

        // Now delete the successor from the right subtree
        // Special case: successor is direct right child
        if (current.right == successor) {
            current.right = successor.right;
        } else {
            // Successor is deeper in the tree
            Node successorParent = findMinParent(current.right);
            successorParent.left = successor.right;
        }
    }

    return root;
}

public static Node deleteRoot(Node root) {
    // Case 1: Root is a leaf
    if (root.left == null && root.right == null) {
        return null;  // Tree becomes empty
    }

    // Case 2a: Root has only right child
    if (root.left == null) {
        return root.right;  // Right child becomes new root
    }

    // Case 2b: Root has only left child
    if (root.right == null) {
        return root.left;  // Left child becomes new root
    }

    // Case 3: Root has two children
    Node successor = findMin(root.right);
    root.data = successor.data;

    // Delete successor from right subtree
    if (root.right == successor) {
        root.right = successor.right;
    } else {
        Node successorParent = findMinParent(root.right);
        successorParent.left = successor.right;
    }

    return root;
}

//recursive
private T findMin(Node<T> node) {
    if (node.left == null) {
        return node.data;  // Base case: no left child means this is minimum
    }
    return findMin(node.left);  // Recursive case: keep going left
}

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

    // Public method
    public void delete(T value) {
        root = delete(root, value);
    }

    // Private recursive helper (overloaded)
    private Node<T> delete(Node<T> node, T value) {
        // Base case: value not found
        if (node == null) {
            return null;
        }

        int comparison = value.compareTo(node.data);

        if (comparison < 0) {
            // Value is in left subtree
            node.left = delete(node.left, value);
            return node;
        } else if (comparison > 0) {
            // Value is in right subtree
            node.right = delete(node.right, value);
            return node;
        } else {
            // Found the node to delete (comparison == 0)

            // Case 1: Leaf node (no children)
            if (node.left == null && node.right == null) {
                return null;
            }

            // Case 2a: Only right child
            if (node.left == null) {
                return node.right;
            }

            // Case 2b: Only left child
            if (node.right == null) {
                return node.left;
            }

            // Case 3: Two children
            // Find the successor (minimum in right subtree)
            T successorValue = findMin(node.right);

            // Replace this node's value with successor's value
            node.data = successorValue;

            // Delete the successor from the right subtree
            node.right = delete(node.right, successorValue);

            // Return the node (now with successor's value)
            return node;
        }
    }

    // Helper method to find minimum value in a subtree
    private T findMin(Node<T> node) {
        while (node.left != null) {
            node = node.left;
        }
        return node.data;
    }
}

