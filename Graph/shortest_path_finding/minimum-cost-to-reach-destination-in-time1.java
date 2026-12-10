
import java.util.*;

class Solution {
    public int minCost(int maxTime, int[][] edges, int[] passingFees) {

        int n = passingFees.length;
        int INF = Integer.MAX_VALUE / 2;

        int[][] dp = new int[maxTime + 1][n];

        for (int[] row : dp) {
            Arrays.fill(row, INF);
        }

        dp[0][0] = passingFees[0];

        for (int time = 0; time <= maxTime; time++) {

            for (int[] edge : edges) {

                int u = edge[0];
                int v = edge[1];
                int travel = edge[2];

                if (time + travel <= maxTime) {

                    if (dp[time][u] != INF) {
                        dp[time + travel][v] =
                            Math.min(dp[time + travel][v],
                            dp[time][u] + passingFees[v]);
                    }

                    if (dp[time][v] != INF) {
                        dp[time + travel][u] =
                            Math.min(dp[time + travel][u],
                            dp[time][v] + passingFees[u]);
                    }
                }
            }
        }

        int ans = INF;

        for (int time = 0; time <= maxTime; time++) {
            ans = Math.min(ans, dp[time][n - 1]);
        }

        return ans == INF ? -1 : ans;
    }
}
