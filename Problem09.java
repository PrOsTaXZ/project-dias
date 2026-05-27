import java.util.Arrays;

public class Problem09 {
    public int networkDelayTime(int[][] times, int n, int k) {
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;

        for (int iter = 0; iter < n - 1; iter++) {
            for (int[] t : times) {
                int u = t[0], v = t[1], w = t[2];
                if (dist[u] != Integer.MAX_VALUE && dist[u] + w < dist[v])
                    dist[v] = dist[u] + w;
            }
        }

        int res = 0;
        for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE) return -1;
            if (dist[i] > res) res = dist[i];
        }
        return res;
    }

    public static void main(String[] args) {
        Problem09 p = new Problem09();
        System.out.println(p.networkDelayTime(new int[][]{{2,1,1},{2,3,1},{3,4,1}}, 4, 2));
        System.out.println(p.networkDelayTime(new int[][]{{1,2,1}}, 2, 1));
        System.out.println(p.networkDelayTime(new int[][]{{1,2,1}}, 2, 2));
    }
}
