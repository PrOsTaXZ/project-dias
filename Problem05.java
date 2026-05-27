import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

class Problem05 {
    public boolean isValidPath(int n, int[][] edges, int source, int destination) {
        ArrayList<Integer>[] adj = new ArrayList[n];
        for (int i = 0; i < n; i++)
            adj[i] = new ArrayList<>();

        for (int[] e : edges) {
            adj[e[0]].add(e[1]);
            adj[e[1]].add(e[0]);
        }

        boolean[] vis = new boolean[n];
        Queue<Integer> q = new LinkedList<>();
        q.offer(source);
        vis[source] = true;

        while (!q.isEmpty()) {
            int node = q.poll();
            if (node == destination) return true;
            for (int next : adj[node]) {
                if (!vis[next]) {
                    vis[next] = true;
                    q.offer(next);
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Problem05 p = new Problem05();
        System.out.println(p.isValidPath(3, new int[][]{{0,1},{1,2},{2,0}}, 0, 2));
        System.out.println(p.isValidPath(6, new int[][]{{0,1},{0,2},{3,5},{5,4},{4,3}}, 0, 5));
        System.out.println(p.isValidPath(1, new int[][]{}, 0, 0));
    }
}
