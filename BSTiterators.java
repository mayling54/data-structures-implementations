public class BinarySearchTree<T extends Comparable<T>> implements Iterable<T> {
    private Node<T> root;

    private static class Node<T> {
        T data;
        Node<T> left;
        Node<T> right;

        Node(T data) {
            this.data = data;
        }
    }

    // ... existing methods (insert, delete, contains) ...

    @Override
    public Iterator<T> iterator() {
        return new BSTIterator();
    }

    private class BSTIterator implements Iterator<T> {
        private Stack<Node<T>> stack;

        public BSTIterator() {
            stack = new Stack<>();
            // Push all left-path nodes from root
            pushLeftPath(root);
        }

        // Helper: push node and all its left descendants
        private void pushLeftPath(Node<T> node) {
            while (node != null) {
                stack.push(node);
                node = node.left;
            }
        }

        @Override
        public boolean hasNext() {
            return !stack.isEmpty();
        }

        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException("No more elements");
            }

            // Pop next in-order node
            Node<T> current = stack.pop();

            // Push all left-path nodes from right subtree
            pushLeftPath(current.right);

            return current.data;
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException("remove not supported");
        }
    }
}
