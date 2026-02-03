package datastructures;

public class NewLinkedList {
    private Node head;
    private Node tail;

    private int length;

    public NewLinkedList(int value) {
        this.head = new Node(value);
        this.tail = head;
        length++;
    }

    class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
        }

        public String toString() {
            return "Value:" + value + ", Next ->" + next;
        }
    }

    public void print() {
        System.out.println("Length : " + length + ", List :" + head);
        /*Node temp = head;
        while (temp != null) {
            System.out.println(temp);
            temp = temp.next;
        }*/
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
        if (head == null) {
            return null;
        }
        Node temp = head;
        head = head.next;
        temp.next = null;
        length--;
        return temp;
    }

    /*review*/
    public Node removeLast() {
        if (head == null) {
            return null;
        }
        if (head.next == null) {
            head = null;
            tail = null;
            length--;
            return head;

        }
        Node result = tail;
        Node temp = head;
        Node pre = head;
        while (temp.next != null) {
            pre = temp;
            temp = temp.next;
        }

        tail = pre;
        tail.next = null;
        length--;
        return result;
    }

    public Node remove(int index) {
        if (head == null || length < index) {
            return null;
        }

        Node node = get(index - 1);
        Node nextNode = node.next;
        node.next = nextNode.next;
        nextNode.next = null;
        length--;
        return nextNode;
    }

    /*review*/
    public Node get(int index) {
        if (head == null || length < index) {
            return null;
        }

        if (head.next == null) {
            length--;
            return head;
        }

        Node temp = head;
        for (int i = 0; i < index; i++) {
            temp = temp.next;
        }

        return temp;
    }

    public void set(int index, int value) {
        Node node = get(index);
        node.value = value;
    }

    public void insert(int index, int value) {
        Node prev = get(index - 1);
        if (prev != null) {
            Node newNode = new Node(value);
            Node temp = prev.next;
            prev.next = newNode;
            newNode.next = temp;
            length++;
        }

    }

    public void reverse() {
        Node temp = head;
        head = tail;
        tail = temp;

        Node before = null;
        Node after = tail.next;
        Node mid = temp;
        for (int i = 0; i < length; i++) {
            after = mid.next;
            mid.next = before;
            before = mid;
            mid = after;
        }


    }


    public static void main(String[] args) {
        NewLinkedList linkedList = new NewLinkedList(10);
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
        System.out.println("get:  " + linkedList.get(3));

        System.out.println("remove:  " + linkedList.remove(3));
        linkedList.print();


        linkedList.set(2, 200);
        linkedList.print();

        linkedList.insert(3, 300);
        linkedList.print();

        linkedList.reverse();
        linkedList.print();


    }

}
