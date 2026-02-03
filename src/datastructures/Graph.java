package datastructures;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public class Graph {

    private HashMap<String, ArrayList<String>> adjList = new HashMap<>();

    public boolean addVertex(String vertex) {
        if (adjList.get(vertex) == null) {
            adjList.put(vertex, new ArrayList<String>());
            return true;
        }
        return false;
    }

    public boolean addEdge(String vertex1, String vertex2) {
        if (adjList.get(vertex1) != null && adjList.get(vertex2) != null) {
            adjList.get(vertex1).add(vertex2);
            adjList.get(vertex2).add(vertex1);
            return true;
        }

        return false;
    }

    public boolean removeEdge(String vertex1, String vertex2) {
        if (adjList.get(vertex1) != null && adjList.get(vertex2) != null) {
            adjList.get(vertex1).remove(vertex2);
            adjList.get(vertex2).remove(vertex1);
            return true;
        }
        return false;
    }


    public boolean removeVertex(String vertex) {
        if (adjList.get(vertex) != null) {
            ArrayList<String> otherVertexs = adjList.get(vertex);

            for (String otherVertex : otherVertexs) {
                adjList.get(otherVertex).remove(vertex);
            }
            adjList.remove(vertex);
            return true;
        }
        return false;
    }

    public void print() {
        System.out.println(adjList);
    }

    public static void main(String[] args) {
        Graph graph = new Graph();
        System.out.println(graph.addVertex("A"));
        System.out.println(graph.addVertex("B"));
        System.out.println(graph.addVertex("C"));
        graph.print();

        System.out.println(graph.addEdge("A", "B"));
        System.out.println(graph.addEdge("A", "C"));
        System.out.println(graph.addEdge("B", "C"));
        graph.print();

        System.out.println(graph.removeEdge("A", "B"));
        graph.print();

        System.out.println(graph.removeVertex("A"));
        graph.print();

        Graph graph1 = new Graph();
        System.out.println(graph1.addVertex("A"));
        System.out.println(graph1.addVertex("B"));
        System.out.println(graph1.addVertex("C"));
        System.out.println(graph1.addVertex("D"));

        graph1.addEdge("A", "B");
        graph1.addEdge("A", "C");
        graph1.addEdge("A", "D");
        graph1.addEdge("B", "D");
        graph1.addEdge("C", "D");

        graph1.print();

        graph1.removeVertex("D");
        graph1.print();





    }


}
