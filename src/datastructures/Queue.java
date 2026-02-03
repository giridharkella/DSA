package datastructures;

public class Queue {
    private Node first;

    private Node last;

    private int length;

    class Node {
        Node next;
        int value;

        public Node(int value) {
            this.value = value;
        }
    }

    public Queue(int value) {
        Node newNode = new Node(value);
        this.first = newNode;
        this.last = newNode;
        length = 1;
    }

    public void enqueue(int value) {
        Node newNode = new Node(value);
        if (first == null) {
            first = newNode;
            last = newNode;
        } else {
            last.next = newNode;
            last = newNode;
        }
        length++;
    }

    public Node dequeue() {

        if (first == null) {
            return null;
        }
        Node temp = first;
        if (first.next == null) {
            first = null;
            last = null;
        } else {
            first = temp.next;
            temp.next = null;
        }
        length--;
        return temp;
    }

    public void print() {
        System.out.println("Length :" + length);
        Node temp = first;
        while (temp != null) {
            System.out.print(temp.value + " ");
            temp = temp.next;
        }
        System.out.println();
    }


    public static void main(String[] args) {
        Queue stack = new Queue(10);
        stack.enqueue(20);
        stack.enqueue(30);
        stack.enqueue(40);
        stack.print();


        System.out.println(stack.dequeue().value);
        stack.print();

        stack.enqueue(400);
        stack.print();
        System.out.println(stack.dequeue().value);
        stack.print();
        System.out.println(stack.dequeue().value);
        System.out.println(stack.dequeue().value);
        System.out.println(stack.dequeue().value);
        stack.print();
        stack.enqueue(20);
        stack.enqueue(30);
        stack.enqueue(40);
        stack.print();
    }

}
