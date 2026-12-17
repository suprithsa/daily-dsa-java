class Solution {

    int[] parent;

    public int find(int x) {

        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    public boolean union(int u, int v) {

        int pu = find(u);
        int pv = find(v);

        if (pu == pv) {
            return false;
        }

        parent[pv] = pu;

        return true;
    }

    public int[] findRedundantDirectedConnection(int[][] edges) {

        int n = edges.length;

        parent = new int[n + 1];

        int[] candidate1 = null;
        int[] candidate2 = null;

        

        for (int i = 0; i <= n; i++) {
            parent[i] = i;
        }

        
        int[] p = new int[n + 1];

        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];

            if (p[v] == 0) {
                p[v] = u;
            } 
            else {

                candidate1 = new int[]{p[v], v};

                candidate2 = new int[]{u, v};


                edge[1] = 0;
            }
        }

    

        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];

            if (v == 0) {
                continue;
            }

            if (!union(u, v)) {

                

                if (candidate1 == null) {
                    return edge;
                }

                return candidate1;
            }
        }


        return candidate2;
    }
}