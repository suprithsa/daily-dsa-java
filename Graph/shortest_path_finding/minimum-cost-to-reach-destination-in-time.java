import java.util.*;

class Solution {
    public int minCost(int maxTime, int[][] edges, int[] passingFees) {
        int n = passingFees.length;
        int INF = 1_000_000_000;
        int[][] dp = new int[maxTime + 1][n];

        for (int[] row : dp) {
            Arrays.fill(row, INF);
        }
        dp[0][0] = passingFees[0];

        for (int time = 0; time <= maxTime; time++) {
            for (int[] edge : edges) {
                int a = edge[0], b = edge[1], travel = edge[2];
                int nextTime = time + travel;

                if (nextTime <= maxTime) {
                    if (dp[time][a] != INF) {
                        dp[nextTime][b] = Math.min(
                            dp[nextTime][b],
                            dp[time][a] + passingFees[b]
                        );
                    }
                    if (dp[time][b] != INF) {
                        dp[nextTime][a] = Math.min(
                            dp[nextTime][a],
                            dp[time][b] + passingFees[a]
                        );
                    }
                }
            }
        }

        int answer = INF;
        for (int time = 0; time <= maxTime; time++) {
            answer = Math.min(answer, dp[time][n - 1]);
        }

        return answer == INF ? -1 : answer;
    }
}