package datastructures;

public class LinkedList {
    private Node head;
    private Node tail;
    private int length;

    public LinkedList(int value) {
        Node newNode = new Node(value);
        head = newNode;
        tail = newNode;
        length = 1;

    }

    public void append(int value) {
        Node newNode = new Node(value);
        if (length == 0) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        length++;

    }

    public Node removeFirst() {
        if (head == null) {
            return null;
        }

        Node temp = head;
        head = head.next;
        length--;
        return temp;

    }

    public Node removeLast() {
        if (head == null) return null;

        Node pre = head, temp = head;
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

    public void prepend(int value) {

        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
            tail = head;

        } else {
            newNode.next = head;
            head = newNode;
        }
        length++;

    }

    public Node get(int index) {

        if (index < 0 || index >= length) {
            return null;
        }

        Node result = head;
        for (int i = 0; i < index; i++) {
            result = result.next;

        }
        return result;
    }


    public boolean set(int index, int value) {

        Node node = get(index);
        if (node != null) {
            node.value = value;
            return true;
        }
        return false;

    }

    public boolean insert(int index, int value) {

        if (index < 0 || index > length) {
            return false;
        }

        if (index == 0) {
            prepend(value);
            return true;
        }

        if (index == length) {
            append(value);
            return true;
        }

        Node node = new Node(value);
        Node temp = get(index - 1);
        node.next = temp.next;
        temp.next = node;
        length++;
        return true;

    }

    public Node remove(int index) {

        if (index < 0 || index >= length) {
            return null;
        }

        if (index == 0) {
            return removeFirst();
        }

        if (index == length - 1) {
            return removeLast();
        }


        Node node = get(index - 1);
        Node indexNode = node.next;
        node.next = indexNode.next;
        indexNode.next = null;

        length--;
        return indexNode;

    }

    public void reverse() {
        Node temp = head;
        head = tail;
        tail = temp;

        Node after = temp.next;
        Node before = null;

        for (int i = 0; i < length; i++) {
            after = temp.next;
            temp.next = before;
            before = temp;
            temp = after;

        }
    }

    public void printList() {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.value);
            temp = temp.next;
        }
    }

    public void getHead() {
        System.out.println("Head : " + head.value);
    }

    public void getTail() {
        System.out.println("Tail : " + tail.value);
    }

    public void getLength() {
        System.out.println("Length : " + length);
    }


    static class Node {
        int value;
        Node next;

        public Node(int value) {
            this.value = value;
        }
    }
}
