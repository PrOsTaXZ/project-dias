import java.util.Arrays;

public class Problem10 {
    public int networkDelayTime(int[][] times, int n, int k) {
        int INF = 100000;
        int[][] dp = new int[n + 1][n + 1];
        for (int i = 1; i <= n; i++) {
            Arrays.fill(dp[i], INF);
            dp[i][i] = 0;
        }
        for (int[] t : times)
            dp[t[0]][t[1]] = t[2];

        for (int m = 1; m <= n; m++)
            for (int i = 1; i <= n; i++)
                for (int j = 1; j <= n; j++)
                    if (dp[i][m] + dp[m][j] < dp[i][j])
                        dp[i][j] = dp[i][m] + dp[m][j];

        int res = 0;
        for (int i = 1; i <= n; i++) {
            if (dp[k][i] >= INF) return -1;
            if (dp[k][i] > res) res = dp[k][i];
        }
        return res;
    }

    public static void main(String[] args) {
        Problem10 p = new Problem10();
        System.out.println(p.networkDelayTime(new int[][]{{2,1,1},{2,3,1},{3,4,1}}, 4, 2));
        System.out.println(p.networkDelayTime(new int[][]{{1,2,1}}, 2, 1));
        System.out.println(p.networkDelayTime(new int[][]{{1,2,1}}, 2, 2));
    }
}
