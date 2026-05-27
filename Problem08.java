import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

public class Problem08 {
    public int networkDelayTime(int[][] times, int n, int k) {
        ArrayList<int[]>[] adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++)
            adj[i] = new ArrayList<>();
        for (int[] t : times)
            adj[t[0]].add(new int[]{t[1], t[2]});

        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>((x, y) -> x[0] - y[0]);
        pq.offer(new int[]{0, k});

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int d = cur[0], u = cur[1];
            if (d > dist[u]) continue;
            for (int[] e : adj[u]) {
                if (dist[u] + e[1] < dist[e[0]]) {
                    dist[e[0]] = dist[u] + e[1];
                    pq.offer(new int[]{dist[e[0]], e[0]});
                }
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
        Problem08 p = new Problem08();
        System.out.println(p.networkDelayTime(new int[][]{{2,1,1},{2,3,1},{3,4,1}}, 4, 2));
        System.out.println(p.networkDelayTime(new int[][]{{1,2,1}}, 2, 1));
        System.out.println(p.networkDelayTime(new int[][]{{1,2,1}}, 2, 2));
    }
}
