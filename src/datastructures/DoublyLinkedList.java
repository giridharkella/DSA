package datastructures;

public class DoublyLinkedList {
    private Node head;
    private Node tail;
    private int length;

    class Node {
        Node prev;
        Node next;
        int value;

        Node(int value) {
            this.value = value;
        }

        public String toString() {
            return "Value:" + value + ", Next ->" + next;
        }
    }

    public DoublyLinkedList(int value) {
        head = new Node(value);
        tail = head;
        length = 1;
    }


    public void append(int value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {

            tail.next = newNode;
            newNode.prev = tail;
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
            head.prev = newNode;
            head = newNode;
        }
        length++;
    }

    public Node removeFirst() {
        if (head == null) {
            return null;
        }

        Node temp = head;
        if (head.next == null) {
            head = null;
            tail = null;
        } else {
            head = head.next;
            head.prev = null;
            temp.next = null;
        }
        length--;
        return temp;
    }

    public Node removeLast() {
        if (head == null) {
            return null;
        }

        Node temp = tail;
        if (head.next == null) {
            head = null;
            tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;
            temp.prev = null;
        }
        length--;
        return temp;
    }

    public Node get(int index) {
        if (head == null || index > length) {
            return null;
        }

        Node temp;
        if (index < length / 2) {
            temp = head;
            for (int i = 0; i < index; i++) {
                temp = temp.next;
            }
        } else {
            temp = tail;
            for (int i = length - 1; i > index; i--) {
                temp = temp.prev;
            }
        }

        return temp;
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
        if (index < 0 || index > length)
            return false;

        if (index == 0) {
            prepend(value);
            return true;
        }

        Node newNode = new Node(value);
        Node node = get(index);
        Node prev = node.prev;

        prev.next = newNode;
        newNode.prev = prev;
        newNode.next = node;
        node.prev = newNode;
        length++;
        return true;


    }

    public Node remove(int index) {
        if (index < 0 || index > length)
            return null;
        if(index == 0)
            return removeFirst();
        if (index == length-1)
            return removeLast();



        Node node = get(index);
        Node prev = node.prev;
        Node next = node.next;

        prev.next = next;
        next.prev = prev;
        node.next = null;
        node.prev = null;

        length--;

        return node;


    }


    public void print() {
        System.out.println("Length : " + length + ", List :" + head);
    }


    public static void main(String[] args) {
        DoublyLinkedList linkedList = new DoublyLinkedList(10);
        linkedList.print();
        linkedList.append(20);
        linkedList.append(30);
        linkedList.append(40);
        linkedList.append(50);
        linkedList.print();

        linkedList.prepend(2);
        linkedList.prepend(1);
        linkedList.print();
        System.out.println("removeFirst:  " + linkedList.removeFirst());
        linkedList.print();
        System.out.println("removeLast:  " + linkedList.removeLast());
        linkedList.print();

        linkedList.print();
        System.out.println("get:  " + linkedList.get(3));

        System.out.println("remove:  " + linkedList.remove(3));
        linkedList.print();


        linkedList.set(2, 200);
        linkedList.print();

        linkedList.insert(3, 300);
        linkedList.print();

        // linkedList.reverse();
        //linkedList.print();

    }
}
