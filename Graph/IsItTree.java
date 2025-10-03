import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.StringTokenizer;
import java.util.LinkedList;

// https://www.spoj.com/problems/PT07Y/

public class IsItTree {
    public static void main(String[] args) throws IOException {

        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
		String line = reader.readLine();
		StringTokenizer st = new StringTokenizer(line, " ");
		int node=Integer.parseInt(st.nextToken()), edge=Integer.parseInt(st.nextToken());

        Map<Integer, List<Integer>> adj = new HashMap<>();
        for (int i = 0; i < edge; i++) {
            line = reader.readLine();
		    st = new StringTokenizer(line, " ");
            int x= Integer.parseInt(st.nextToken()), y= Integer.parseInt(st.nextToken());

            adj.computeIfAbsent(x, k -> new ArrayList<>()).add(y);
            adj.computeIfAbsent(y, k -> new ArrayList<>()).add(x);

            
        }

        if (isTree(node, edge, adj)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }

    private static boolean isTree(int node, int edge, Map<Integer, List<Integer>> adj) {
        
        boolean nodeCheck = (edge == node - 1);
        boolean isConnected = false;
        boolean[] visited = new boolean[node+1];
        int comp = 0;
        for(int i = 1 ; i <= node ; i++) {
            if (visited[i]) {
                continue;
            }
            Queue<Integer> queue = new LinkedList<>();
            queue.offer(i);
            comp++;
            while (!queue.isEmpty()) {
               int curr = queue.poll();
               visited[curr] = true;
               List<Integer> neighbors = adj.getOrDefault(curr, new ArrayList<>());
               for ( int x : neighbors) {
                if (!visited[x]) {
                    visited[x] = true;
                    queue.offer(x);
                }
               }

                
            }
        }
        isConnected = (comp == 1);
        return nodeCheck && isConnected;
    }
}