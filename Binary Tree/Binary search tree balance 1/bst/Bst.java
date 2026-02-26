public class Bst {

    class Node {
        private int value;
        private Node left;
        private Node right;
        private int height;

        public Node(int value) {
            this.value = value;
            this.left = null;
            this.right = null;
            this.height = 0;
        }

        public int getValue() {
            return value;
        }
    }

    private Node root;

    public Bst() {
        root = null;
    }

    // Public insert method
    public void insert(int value) {
        root = insert(root, value);
    }

    // Height of a node
    private int height(Node node) {
        if (node == null) {
            return -1;
        }
        return node.height;
    }

    // Private recursive insert
    private Node insert(Node node, int value) {
        if (node == null) {
            return new Node(value);
        }

        if (value < node.value) {
            node.left = insert(node.left, value);
        } else if (value > node.value) {
            node.right = insert(node.right, value);
        }

        node.height = Math.max(height(node.left), height(node.right)) + 1;
        return node;
    }

    // Public display method
    public void display() {
        if (root == null) {
            System.out.println("Tree is empty.");
            return;
        }
        display(root, "", true);
    }

    // Pretty recursive tree display
    private void display(Node node, String indent, boolean isRight) {
        if (node.right != null) {
            display(node.right, indent + (isRight ? "        " : " |      "), true);
        }

        System.out.println(indent + (isRight ? " /-- " : " \\-- ") + node.value);

        if (node.left != null) {
            display(node.left, indent + (isRight ? " |      " : "        "), false);
        }
    }
}
