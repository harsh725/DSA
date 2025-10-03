import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;


public class BUGLIFE {
    
    public static void main (String[] args) throws java.lang.Exception
	{
        // https://www.spoj.com/problems/BUGLIFE/
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
		String line = reader.readLine();
		StringTokenizer st = new StringTokenizer(line, " ");
		int testcases =Integer.parseInt(st.nextToken());

        for (int t = 1; t <= testcases; t++) {
            line = reader.readLine();
            st = new StringTokenizer(line, " ");
            int node=Integer.parseInt(st.nextToken()), edge=Integer.parseInt(st.nextToken());
            

            Map<Integer, List<Integer>> graph = new HashMap<>();
            for (int i = 0; i < edge; i++) {
                line = reader.readLine();
                st = new StringTokenizer(line, " ");
                int x = Integer.parseInt(st.nextToken()), y = Integer.parseInt(st.nextToken());
                graph.computeIfAbsent(x , k -> new ArrayList<>()).add(y);
                graph.computeIfAbsent(y , k -> new ArrayList<>()).add(x);

            }

            boolean[] vis = new boolean [node+1];
            boolean[] color = new boolean [node+1];
            boolean isBipartite = false;
            for( int i = 1 ; i<=node ; i++) 
            {
                if (vis[i] == false) {
                    isBipartite = dfs(graph, i , vis , color, true);    
                    if (!isBipartite) {
                        break;
                    }
                }
                
            }
            


            System.out.println("Scenario #" + t + ":");
            if (isBipartite) {
                System.out.println("No suspicious bugs found!");
            } else {
                System.out.println("Suspicious bugs found!");
            }
    	}
    }

    private static boolean dfs(Map<Integer, List<Integer>> graph , int node , boolean[] vis , boolean[] colors, boolean cc ) {

        vis[node] = true;
        colors[node] = cc;
        List<Integer> neighbors = graph.getOrDefault(node, new ArrayList<>());

        for(int x: neighbors) {
            if (vis[x]) {
                if (colors[x] == cc) {
                    return false;
                }
            } else {
                boolean res = dfs(graph, x, vis, colors, !cc);
                if (!res) {
                    return res;
                }
            }
        }
        return true;
    }
}