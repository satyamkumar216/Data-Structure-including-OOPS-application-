package DataStructure;

public class BinaryNode  extends Node{


    int height;

        public BinaryNode left;
        public BinaryNode right;

        public BinaryNode(int data) {
            super(data); // Calls the parent Node constructor
            this.left = null;
            this.right = null;
            this.height = 0;
        }

    public int getValue() {
        return this.data;
    }
}
