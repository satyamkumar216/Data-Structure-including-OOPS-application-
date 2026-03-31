package DataStructure;

public class BinaryTree {
    private BinaryNode root;

    // Public method to start insertion
    public void insert(int data) {
        root = insertRec(root, data);
    }

    // Recursive helper for insertion
    private BinaryNode insertRec(BinaryNode root, int data) {
        if (root == null) {
            root = new BinaryNode(data);
            return root;
        }
        if (data < root.data) {
            root.left = insertRec(root.left, data);
        } else if (data > root.data) {
            root.right = insertRec(root.right, data);
        }
        return root;
    }

    // Public method to print the tree (Inorder Traversal)
    public void displayInorder() {
        System.out.print("Binary Tree (Inorder): ");
        inorderRec(root);
        System.out.println();
    }

    private void inorderRec(BinaryNode root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.print(root.data + " ");
            inorderRec(root.right);
        }
    }
}
