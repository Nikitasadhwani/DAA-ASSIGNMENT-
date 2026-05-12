import java.util.*;

public class GraphRepresentation {
    public static void main(String[] args) {
        int vertices = 4;
        // Adjacancy Matrix
        int[][] matrix = new int[vertices][vertices];
        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                if (i != j) matrix[i][j] = 1;
            }
        }
        //Adjacancy List
        LinkedList<Integer>[] adjList = new LinkedList[vertices];
        for (int i = 0; i < vertices; i++) {
            adjList[i] = new LinkedList<>();
            for (int j = 0; j < vertices; j++) {
                if (i != j) adjList[i].add(j);
            }
        }
        System.out.println("Adjacency Matrix:");
        for (int[] row : matrix) System.out.println(Arrays.toString(row));

        System.out.println("\nAdjacency List:");
        for (int i = 0; i < vertices; i++) System.out.println(i + " -> " + adjList[i]);
    }
}
