import java.util.*;

class Traversal {
    // Graph representation using adjacency list
    private Map<Integer, List<Integer>> graph;
    
    // Constructor
    public Traversal() {
        this.graph = new HashMap<>();
    }
    
    // Add edge to the graph
    public void addEdge(int source, int destination) {
        graph.computeIfAbsent(source, k -> new ArrayList<>()).add(destination);
        // For undirected graph, add the reverse edge too
        graph.computeIfAbsent(destination, k -> new ArrayList<>()).add(source);
    }
    
    // Depth-First Search (DFS) traversal
    public void dfs(int startNode) {
        Set<Integer> visited = new HashSet<>();
        System.out.print("DFS Traversal: ");
        dfsHelper(startNode, visited);
        System.out.println();
    }
    
    private void dfsHelper(int node, Set<Integer> visited) {
        visited.add(node);
        System.out.print(node + " ");
        
        List<Integer> neighbors = graph.getOrDefault(node, new ArrayList<>());
        for (int neighbor : neighbors) {
            if (!visited.contains(neighbor)) {
                dfsHelper(neighbor, visited);
            }
        }
    }
    
    // Breadth-First Search (BFS) traversal
    public void bfs(int startNode) {
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();
        
        visited.add(startNode);
        queue.offer(startNode);
        
        System.out.print("BFS Traversal: ");
        
        while (!queue.isEmpty()) {
            int node = queue.poll();
            System.out.print(node + " ");
            
            List<Integer> neighbors = graph.getOrDefault(node, new ArrayList<>());
            for (int neighbor : neighbors) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.offer(neighbor);
                }
            }
        }
        System.out.println();
    }
    
    // Display the graph
    public void displayGraph() {
        System.out.println("Graph representation:");
        for (Map.Entry<Integer, List<Integer>> entry : graph.entrySet()) {
            System.out.println("Node " + entry.getKey() + " -> " + entry.getValue());
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        // Hello World message
        System.out.println("Hello World! Welcome to Graph Traversal Demo");
        System.out.println("==========================================\n");
        
        // Create a new graph
        Traversal traversal = new Traversal();
        
        // Add edges to create a sample graph
        // Creating a graph: 0-1-2
        //                   |   |
        //                   3-4-5
        traversal.addEdge(0, 1);
        traversal.addEdge(0, 3);
        traversal.addEdge(1, 2);
        traversal.addEdge(1, 4);
        traversal.addEdge(2, 5);
        traversal.addEdge(3, 4);
        traversal.addEdge(4, 5);
        
        // Display the graph structure
        traversal.displayGraph();
        
        // Perform DFS traversal
        traversal.dfs(0);
        
        // Perform BFS traversal
        traversal.bfs(0);
        
        System.out.println("\nGraph traversal completed successfully!");
    }
}
