
import java.util.*;

class Solution {

    public int minPushBox(char[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int[] dirs = {-1, 0, 1, 0, -1};

        int sr = 0, sc = 0;
        int br = 0, bc = 0;
        int tr = 0, tc = 0;

        
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 'S') {
                    sr = i;
                    sc = j;
                }

                if (grid[i][j] == 'B') {
                    br = i;
                    bc = j;
                }

                if (grid[i][j] == 'T') {
                    tr = i;
                    tc = j;
                }
            }
        }

       
        int[][][][] dist = new int[m][n][m][n];

        for (int[][][] a : dist) {
            for (int[][] b : a) {
                for (int[] c : b) {
                    Arrays.fill(c, Integer.MAX_VALUE);
                }
            }
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        dist[sr][sc][br][bc] = 0;

        pq.offer(new int[]{0, sr, sc, br, bc});

        while (!pq.isEmpty()) {

            int[] curr = pq.poll();

            int pushes = curr[0];

            int pr = curr[1];
            int pc = curr[2];

            int boxR = curr[3];
            int boxC = curr[4];

            if (pushes != dist[pr][pc][boxR][boxC]) {
                continue;
            }

            if (boxR == tr && boxC == tc) {
                return pushes;
            }

            for (int d = 0; d < 4; d++) {

                int nr = pr + dirs[d];
                int nc = pc + dirs[d + 1];

                if (nr < 0 || nr >= m ||
                    nc < 0 || nc >= n ||
                    grid[nr][nc] == '#') {
                    continue;
                }

                int newBoxR = boxR;
                int newBoxC = boxC;
                int newPushes = pushes;

                
                if (nr == boxR && nc == boxC) {

                    newBoxR = boxR + dirs[d];
                    newBoxC = boxC + dirs[d + 1];


                    if (newBoxR < 0 || newBoxR >= m ||
                        newBoxC < 0 || newBoxC >= n ||
                        grid[newBoxR][newBoxC] == '#') {
                        continue;
                    }

                    newPushes++;
                }

                if (newPushes <
                    dist[nr][nc][newBoxR][newBoxC]) {

                    dist[nr][nc][newBoxR][newBoxC] =
                        newPushes;

                    pq.offer(new int[]{
                        newPushes,
                        nr, nc,
                        newBoxR, newBoxC
                    });
                }
            }
        }

        return -1;
    }
}