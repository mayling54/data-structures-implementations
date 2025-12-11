public class TrieNode {
    private static final int ALPHABET_SIZE = 26;

    private TrieNode[] children;
    private boolean isEndOfWord;

    /**
     * Creates a new trie node with no children.
     */
    public TrieNode() {
        children = new TrieNode[ALPHABET_SIZE];
        isEndOfWord = false;
    }

    /**
     * Returns the child node for the given character.
     * @param c the character (must be lowercase a-z)
     * @return the child node, or null if no child exists
     */
    public TrieNode getChild(char c) {
        return children[c - 'a'];
    }

    /**
     * Sets the child node for the given character.
     * @param c the character (must be lowercase a-z)
     * @param node the child node to set
     */
    public void setChild(char c, TrieNode node) {
        children[c - 'a'] = node;
    }

    /**
     * Checks if a child exists for the given character.
     * @param c the character to check
     * @return true if a child exists for this character
     */
    public boolean hasChild(char c) {
        return children[c - 'a'] != null;
    }

    /**
     * Marks this node as the end of a word.
     */
    public void setEndOfWord(boolean isEnd) {
        this.isEndOfWord = isEnd;
    }

    /**
     * Checks if this node marks the end of a word.
     * @return true if this node is the end of a complete word
     */
    public boolean isEndOfWord() {
        return isEndOfWord;
    }

    /**
     * Checks if this node has any children.
     * @return true if at least one child exists
     */
    public boolean hasChildren() {
        for (TrieNode child : children) {
            if (child != null) {
                return true;
            }
        }
        return false;
    }

    /**
     * Returns the array of children (for iteration purposes).
     * @return the children array
     */
    public TrieNode[] getChildren() {
        return children;
    }

    /**
     * Inserts a word into the trie.
     * @param word the word to insert (lowercase letters only)
     */
    public void insert(String word) {
        TrieNode current = root;

        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);

            // If no child exists for this character, create one
            if (!current.hasChild(c)) {
                current.setChild(c, new TrieNode());
            }

            // Move to the child node
            current = current.getChild(c);
        }

        // Mark the last node as end of word
        current.setEndOfWord(true);
    }

    /**
     * Traverses the trie following the given string.
     * @param str the string to follow
     * @return the node at the end of the path, or null if path doesn't exist
     */
    private TrieNode findNode(String str) {
        TrieNode current = root;

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);

            if (!current.hasChild(c)) {
                return null;
            }

            current = current.getChild(c);
        }

        return current;
    }

    // Simplified implementations using the helper
    public boolean search(String word) {
        TrieNode node = findNode(word);
        return node != null && node.isEndOfWord();
    }

    public boolean startsWith(String prefix) {
        return findNode(prefix) != null;
    }

    /**
     * Returns all words in the trie that start with the given prefix.
     * @param prefix the prefix to search for
     * @return list of all words with this prefix
     */
    public List<String> autocomplete(String prefix) {
        List<String> results = new ArrayList<>();
        TrieNode prefixNode = findNode(prefix);

        if (prefixNode == null) {
            return results;  // No words with this prefix
        }

        // Collect all words starting from this node
        collectWords(prefixNode, new StringBuilder(prefix), results);
        return results;
    }

    /**
     * Helper method to collect all words in the subtree rooted at node.
     * Uses DFS to explore all paths.
     */
    private void collectWords(TrieNode node, StringBuilder currentWord, List<String> results) {
        // If this node marks end of word, add current word to results
        if (node.isEndOfWord()) {
            results.add(currentWord.toString());
        }

        // Explore all children
        TrieNode[] children = node.getChildren();
        for (int i = 0; i < 26; i++) {
            if (children[i] != null) {
                char c = (char) ('a' + i);
                currentWord.append(c);                    // Add character
                collectWords(children[i], currentWord, results);  // Recurse
                currentWord.deleteCharAt(currentWord.length() - 1);  // Backtrack
            }
        }
    }

    /**
     * Deletes a word from the trie.
     * @param word the word to delete
     * @return true if the word was deleted, false if it wasn't in the trie
     */
    public boolean delete(String word) {
        return deleteHelper(root, word, 0);
    }

    /**
     * Recursive helper for delete operation.
     * @param node current node
     * @param word word being deleted
     * @param index current character index in word
     * @return true if the word was deleted somewhere in this subtree
     */
    private boolean deleteHelper(TrieNode node, String word, int index) {
        // Base case: we've processed all characters
        if (index == word.length()) {
            // Word doesn't exist in trie
            if (!node.isEndOfWord()) {
                return false;
            }

            // Unmark as end of word
            node.setEndOfWord(false);

            // Word was deleted
            return true;
        }

        // Recursive case: process next character
        char c = word.charAt(index);
        TrieNode child = node.getChild(c);

        // Path doesn't exist—word not in trie
        if (child == null) {
            return false;
        }

        // Recurse to process rest of word
        boolean deleted = deleteHelper(child, word, index + 1);

        if (!deleted) {
            return false;
        }

        // If child became unnecessary (no children, not end of another word), prune it
        if (!child.isEndOfWord() && !child.hasChildren()) {
            node.setChild(c, null);
        }

        // A word was deleted in this subtree
        return true;
    }

}
