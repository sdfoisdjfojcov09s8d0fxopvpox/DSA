class Main {
  public static void main(String[] args) {
    // 1. Define the vertices (buildings) based on the campus map

    String[] vertices = {
      "Liberal Arts", // 0 
      "Student Services", // 1
      "Health Careers & Sciences", // 2
      "Health Technologies Center", // 3
      "Recreation Center", // 4
      "Technology Learning Center", // 5
      "Business & Technology", // 6
      "Theatre" // 7
    };

    // 2-Define Edges

    int[][] edges = {
      {7, 6},
      {6, 5},
      {5, 4},
      {7, 0},
      {0, 1},
      {1, 2},
      {2, 3},
      {2, 4},
      {0, 6},

      {6, 7},
      {5, 6},
      {4, 5},
      {0, 7},
      {1, 0},
      {2, 1},
      {3, 2},
      {4, 2},
      {6, 0}
    };
    

    // 3. Create the graph (name "graph") using the vertices and edges

    UnweightedGraph<String> graph = new UnweightedGraph<>(vertices, edges);

    // 4. Perform a depth-first search (name "dfs")(DFS) starting from the "Business & Technology" building

    UnweightedGraph<String>.SearchTree dfs = graph.dfs(6);

    // 5. Retrieve and print the search order of the DFS traversal

    System.out.println("DFS traversal order: " + dfs.getSearchOrder());
    System.out.println();

    // 6. Print the parent-child relationships for each vertex during the DFS traversal

    System.out.println("Parent-child relationships during DFS traversal:");
    for (int i = 0; i < graph.getSize(); i++) {
      int parent = dfs.getParent(i);
      if (parent == -1) {
        System.out.println("vertex " + graph.getVertex(i)); //stop out of bounds error
        continue;
      }
      System.out.println(graph.getVertex(parent) + " -> " + graph.getVertex(i));
    }

    // 7. Call the printPath method (assuming this method exists in the UnweightedGraph class)

    System.out.println();
    System.out.println("printPath");
    dfs.printPath(3); 
    System.out.println();
    dfs.printPath(1);
    System.out.println();
    dfs.printPath(4);

     // 8. Call printTree() to print the entire DFS tree (assuming this method exists in the UnweightedGraph class)
    
    System.out.println();
    System.out.println();
    System.out.println("full tree");
    dfs.printTree();

  }
}