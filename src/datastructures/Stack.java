package datastructures;

public class Stack {

    private Node top;

    private int length;

    class Node {
        int value;
        Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    public Stack(int value) {
        this.top = new Node(value);
        this.length = 1;
    }


    public void push(int value) {
        Node newNode = new Node(value);
        if (top == null) {
            top = newNode;
        } else {
            newNode.next = top;
            top = newNode;
        }
        length++;
    }

    public Node pop() {
        if (top == null) {
            return null;
        }

        Node temp = top;
        top = temp.next;
        temp.next = null;
        length--;
        return temp;
    }

    public void print() {

        System.out.println("Length :" + length);

        Node temp = top;
        while (temp != null) {
            System.out.print(temp.value + ",");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Stack stack = new Stack(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.print();


        System.out.println(stack.pop().value);
        stack.print();

        stack.push(400);
        stack.print();
        System.out.println(stack.pop().value);
        stack.print();
        System.out.println(stack.pop().value);
        System.out.println(stack.pop().value);
        System.out.println(stack.pop().value);
        stack.print();
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.print();
    }

}
