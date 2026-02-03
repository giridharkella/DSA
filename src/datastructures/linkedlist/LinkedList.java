package datastructures.linkedlist;

public class LinkedList {

    private Node head;
    private Node tail;
    private int length;

    class Node {
        Node next;
        int value;

        public Node(int value) {
            this.value = value;
        }
    }

    public LinkedList(int value) {
        Node newNode = new Node(value);
        head = newNode;
        tail = newNode;
        length++;
    }

    public void append(int value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        length++;
    }

    public void prepend(int value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
        length++;
    }

    public Node removeFirst() {
        if (head == null) return null;

        Node temp = head;
        head = head.next;

        length--;
        return temp;
    }

    public Node removeLast() {
        if (head == null) return null;

        Node temp = head;
        Node pre = head;
        if (head.next == null) {
            head = null;
            tail = null;
            length--;
            return pre;
        }

        while (temp.next != null) {
            pre = temp;
            temp = temp.next;
        }

        tail = pre;
        tail.next = null;
        length--;
        return temp;
    }


    public void print() {
        System.out.print("Length : " + length + ", Values[");
        Node temp = head;
        while (temp != null) {
            System.out.print(" " + temp.value);
            temp = temp.next;
        }
        System.out.println("]");
    }

    public static void main(String[] args) {
        LinkedList linkedList = new LinkedList(10);
        linkedList.print();
        linkedList.append(20);
        linkedList.append(30);
        linkedList.append(40);
        linkedList.append(50);
        linkedList.print();

        linkedList.prepend(2);
        linkedList.prepend(1);
        linkedList.print();
        System.out.println("removeFirst:  " + linkedList.removeFirst().value);
        linkedList.print();
        System.out.println("removeLast:  " + linkedList.removeLast().value);
        linkedList.print();
//        System.out.println("get:  " + linkedList.get(3));
//
//        System.out.println("remove:  " + linkedList.remove(3));
//        linkedList.print();


//        linkedList.set(2, 200);
//        linkedList.print();
//
//        linkedList.insert(3, 300);
//        linkedList.print();
//
//        linkedList.reverse();
//        linkedList.print();

    }


}
