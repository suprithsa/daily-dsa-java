import java.util.*;

class Solution {

    public List<Integer> eventualSafeNodes(int[][] graph) {

        int n = graph.length;

        int[] visited = new int[n];

        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            if (dfs(i, graph, visited)) {
                result.add(i);
            }
        }

        return result;
    }

    private boolean dfs(int node, int[][] graph, int[] visited) {

      
        if (visited[node] == 1) {
            return false;
        }

       
        if (visited[node] == 2) {
            return true;
        }

       
        visited[node] = 1;

       
        for (int neighbor : graph[node]) {

            if (!dfs(neighbor, graph, visited)) {
                return false;
            }
        }

        
        visited[node] = 2;

        return true;
    }
}