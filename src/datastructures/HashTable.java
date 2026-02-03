package datastructures;

import java.util.ArrayList;

public class HashTable {
    private int size = 7;
    private Node[] dataMap;

    class Node {
        private String key;
        private int value;
        private Node next;

        public Node(String key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    public HashTable() {
        this.dataMap = new Node[size];
    }

    public void set(String key, int value) {
        int index = hash(key);
        Node newNode = new Node(key, value);
        if (dataMap[index] == null) {
            dataMap[index] = newNode;
        } else {
            Node temp = dataMap[index];
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }

    }

    public int get(String key) {
        int index = hash(key);
        Node temp = dataMap[index];
        while (temp != null) {
            if (temp.key.equals(key)) return temp.value;
            temp = temp.next;
        }
        return 0;
    }

    public ArrayList<String> keys() {
        ArrayList<String> keys = new ArrayList<>();
        for (int i = 0; i < dataMap.length; i++) {
            Node temp = dataMap[i];
            while (temp != null) {
                keys.add(temp.key);
                temp = temp.next;
            }
        }
        return keys;
    }

    private int hash(String key) {
        int hash = 0;
        char[] keyChars = key.toCharArray();
        for (int asciiValue : keyChars) {
            hash = (hash + asciiValue * 23) % dataMap.length;

        }
        return hash;
    }

    private void print() {
        for (int i = 0; i < dataMap.length; i++) {
            System.out.println(i + ":");
            Node temp = dataMap[i];
            while (temp != null) {
                System.out.println("   {" + temp.key + " = " + temp.value + "}");
                temp = temp.next;
            }
        }
    }

    public static void main(String[] args) {

        HashTable hashTable = new HashTable();
        //hashTable.print();

        hashTable.set("nails", 100);
        hashTable.set("tiles", 50);
        hashTable.set("lumber", 80);
        hashTable.set("bolts", 200);
        hashTable.set("screws", 140);

        hashTable.print();

        System.out.println(hashTable.get("lumber"));

        System.out.println(hashTable.get("wood"));

        System.out.println(hashTable.keys());

        System.out.println(itemCommon(new String[]{"1", "2", "3"}, new String[]{"5", "6", "4"}));

    }


    private static boolean itemCommon(String[] a1, String[] a2) {
        HashTable hashTable = new HashTable();
        for (String a : a1) {
            hashTable.set(a, 1);
        }

        for (String b : a2) {
            if (hashTable.get(b) != 0) return true;
        }
        return false;
    }
}
