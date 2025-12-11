//pre-in-post order traversal sample
//to iteratively do so use a explicit stack
public class TreeTraversal {

    public static class Node {
        int data;
        Node left;
        Node right;

        public Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    /**
     * Pre-order traversal: Root → Left → Right
     *
     * @param root the root of the tree (or subtree)
     */
    public static void preOrder(Node root) {
        // Base case: empty tree
        if (root == null) {
            return;
        }

        // 1. Process root (visit current node)
        System.out.print(root.data + " ");

        // 2. Recursively traverse left subtree
        preOrder(root.left);

        // 3. Recursively traverse right subtree
        preOrder(root.right);
        //alter above to get different order
    }
}
//level order traversal using a queue
import java.util.LinkedList;
import java.util.Queue;

/**
 * Level-order traversal: Visit nodes level by level
 *
 * @param root the root of the tree
 */
public static void levelOrder(Node root) {
    // Base case: empty tree
    if (root == null) {
        return;
    }

    // Create a queue and add the root
    Queue<Node> queue = new LinkedList<>();
    queue.add(root);

    // Process nodes level by level
    while (!queue.isEmpty()) {
        // Dequeue the front node
        Node current = queue.remove();

        // Process it (print)
        System.out.print(current.data + " ");

        // Enqueue left child
        if (current.left != null) {
            queue.add(current.left);
        }

        // Enqueue right child
        if (current.right != null) {
            queue.add(current.right);
        }
    }
}


