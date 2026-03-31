package DataStructure;

public class BinarySearchTree  {
    private BinaryNode root;

    public BinarySearchTree() {
    }

    public int height(BinaryNode node) {
        if (node == null) {
            return -1;
        }
        return node.height;
    }

    public boolean isEmpty() {
        return root == null;
    }

    // PUBLIC INSERT: The method you call from your main file
    public void insert(int data) {
        root = insert(data, root);
    }

    // PRIVATE INSERT: The recursive engine that does the actual work
    private BinaryNode insert(int data, BinaryNode node) {
        if (node == null) {
            return new BinaryNode(data);
        }

        if (data < node.data) {
            node.left = insert(data, node.left);
        } else if (data > node.data) {
            node.right = insert(data, node.right);
        }

        node.height = Math.max(height(node.left), height(node.right)) + 1;
        return node;
    }

    public void populate(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            this.insert(nums[i]);
        }
    }

    public void populatedSorted(int[] nums) {
        populatedSorted(nums, 0, nums.length);
    }

    private void populatedSorted(int[] nums, int start, int end) {
        if (start >= end) {
            return;
        }
        int mid = (start + end) / 2;
        this.insert(nums[mid]);
        populatedSorted(nums, start, mid);
        populatedSorted(nums, mid + 1, end);
    }

    public boolean balanced() {
        return balanced(root);
    }

    private boolean balanced(BinaryNode node) {
        if (node == null) {
            return true;
        }
        return Math.abs(height(node.left) - height(node.right)) <= 1 && balanced(node.left) && balanced(node.right);
    }

    public void display() {
        display(this.root, "Root Node: ");
    }

    private void display(BinaryNode node, String details) {
        if (node == null) {
            return;
        }
        System.out.println(details + node.data);
        display(node.left, "Left child of " + node.data + " : ");
        display(node.right, "Right child of " + node.data + " : ");


        System.out.println(" this is in tree branch ");
    }

}
