package datastructures;

public class BST {
    public Node root;

    class Node {
        int value;
        Node left;
        Node right;

        public Node(int value) {
            this.value = value;
        }

    }

    public boolean insert(int value) {
        Node newNode = new Node(value);
        if (root == null) {
            root = newNode;
            return true;
        }

        Node temp = root;
        while (temp != null) {
            if (temp.value == value) return false;

            else if (temp.value > newNode.value) {
                if (temp.left == null) {
                    temp.left = newNode;
                    return true;
                }
                temp = temp.left;

            } else {
                if (temp.right == null) {
                    temp.right = newNode;
                    return true;
                }
                temp = temp.right;
            }
        }
        return false;
    }

    public boolean contains(int value) {
        if (root == null) return false;

        Node temp = root;

        while (temp != null) {
            if (temp.value == value) return true;

            else if (value < temp.value) {
                temp = temp.left;

            } else {
                temp = temp.right;
            }
        }
        return false;

    }

    public static void main(String[] args) {
        BST bst = new BST();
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