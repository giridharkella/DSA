package datastructures;


public class Main {
    public static void main(String[] args) {
        LinkedList linkedList = new LinkedList(0);


        linkedList.append(1);


        linkedList.append(2);

        linkedList.append(3);

        linkedList.printList();

        System.out.println(linkedList.insert(2, 22));

        linkedList.printList();

        System.out.println("---------");
        System.out.println(linkedList.remove(2).value);
        System.out.println("---------");
        linkedList.printList();

        System.out.println("---------");

        linkedList.reverse();
        linkedList.printList();



    }

}
