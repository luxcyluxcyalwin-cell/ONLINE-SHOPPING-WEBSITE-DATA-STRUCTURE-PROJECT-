
import java.util.Collection;
import java.util.TreeSet;

public class CategoryBinaryTree {

    private static class Node {
        String value;
        Node left;
        Node right;

        Node(String value) {
            this.value = value;
        }
    }

    private Node root;

    // Insert a category.
    public void insert(String category) {
        if (category == null || category.trim().isEmpty()) {
            return;
        }

        root = insertNode(root, category.trim());
    }

    private Node insertNode(Node node, String value) {
        if (node == null) {
            return new Node(value);
        }

        int comparison = value.compareToIgnoreCase(node.value);

        if (comparison < 0) {
            node.left = insertNode(node.left, value);
        } else if (comparison > 0) {
            node.right = insertNode(node.right, value);
        }

        return node;
    }

    // Rebuild the tree using categories that still exist.
    public void rebuild(Collection<String> categories) {
        root = null;

        if (categories == null) {
            return;
        }

        TreeSet<String> uniqueCategories =
                new TreeSet<>(String.CASE_INSENSITIVE_ORDER);

        for (String category : categories) {
            if (category != null && !category.trim().isEmpty()) {
                uniqueCategories.add(category.trim());
            }
        }

        for (String category : uniqueCategories) {
            insert(category);
        }
    }

    // Search for a category.
    public boolean contains(String category) {
        if (category == null || category.trim().isEmpty()) {
            return false;
        }

        return containsNode(root, category.trim());
    }

    private boolean containsNode(Node node, String value) {
        if (node == null) {
            return false;
        }

        int comparison = value.compareToIgnoreCase(node.value);

        if (comparison == 0) {
            return true;
        }

        if (comparison < 0) {
            return containsNode(node.left, value);
        }

        return containsNode(node.right, value);
    }

    // Inorder: Left -> Root -> Right.
    public void displayInOrder() {
        if (root == null) {
            System.out.println("Category tree is empty.");
            return;
        }

        System.out.println("Inorder traversal (alphabetical):");
        inOrder(root);
        System.out.println();
    }

    private void inOrder(Node node) {
        if (node != null) {
            inOrder(node.left);
            System.out.print(node.value + "  ");
            inOrder(node.right);
        }
    }

    // Preorder: Root -> Left -> Right.
    public void displayPreOrder() {
        if (root == null) {
            System.out.println("Category tree is empty.");
            return;
        }

        System.out.println("Preorder traversal (Root-Left-Right):");
        preOrder(root);
        System.out.println();
    }

    private void preOrder(Node node) {
        if (node != null) {
            System.out.print(node.value + "  ");
            preOrder(node.left);
            preOrder(node.right);
        }
    }

    // Postorder: Left -> Right -> Root.
    public void displayPostOrder() {
        if (root == null) {
            System.out.println("Category tree is empty.");
            return;
        }

        System.out.println("Postorder traversal (Left-Right-Root):");
        postOrder(root);
        System.out.println();
    }

    private void postOrder(Node node) {
        if (node != null) {
            postOrder(node.left);
            postOrder(node.right);
            System.out.print(node.value + "  ");
        }
    }
}
