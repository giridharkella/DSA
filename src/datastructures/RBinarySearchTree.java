package datastructures;

public class RBinarySearchTree {
    private Node root;

    class Node {
        Node left;
        Node right;
        int value;

        public Node(int value) {
            this.value = value;
        }
    }


    public void insert(int value) {
        if (root == null) {
            root = new Node(value);

        }
        insert(root, value);
    }

    private Node insert(Node currentNode, int value) {
        if (currentNode == null) new Node(value);

        if (value < currentNode.value) {
            currentNode.left = insert(currentNode.left, value);
        } else {
            currentNode.right = insert(currentNode.right, value);
        }
        return currentNode;

    }

    public boolean contains(int value) {
        return contains(root, value);
    }

    private boolean contains(Node currentNode, int value) {
        if (currentNode == null) return false;

        if (currentNode.value == value) return true;
        else if (value < currentNode.value) {
            return contains(currentNode.left, value);
        } else {
            return contains(currentNode.right, value);
        }
    }

    private void deleteNode(int value) {
        deleteNode(root, value);
    }


    private Node deleteNode(Node currentNode, int value) {
        if (value < currentNode.value) {
            currentNode = deleteNode(currentNode.left, value);
        } else {
            currentNode = deleteNode(currentNode.right, value);
        }
        return null;
    }

    public static void main(String[] args) {
        RBinarySearchTree bst = new RBinarySearchTree();
        System.out.println("root: " + bst.root);
        System.out.println(bst.contains(17));
        bst.insert(47);
        bst.insert(21);
        bst.insert(76);
        bst.insert(18);
        bst.insert(52);
        bst.insert(82);
        bst.insert(27);
        bst.insert(47);

        System.out.println(bst.contains(76));

        System.out.println(bst.contains(27));

        System.out.println(bst.contains(17));


    }

}
