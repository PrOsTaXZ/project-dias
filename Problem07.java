import java.util.ArrayList;

public class Problem07 {
    public boolean isBipartitionPossible(int n, int[][] dislikes) {
        ArrayList<Integer>[] adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++)
            adj[i] = new ArrayList<>();
        for (int[] d : dislikes) {
            adj[d[0]].add(d[1]);
            adj[d[1]].add(d[0]);
        }

        int[] color = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            if (color[i] == 0) {
                if (!dfs(adj, color, i, 1))
                    return false;
            }
        }
        return true;
    }

    private boolean dfs(ArrayList<Integer>[] adj, int[] color, int node, int c) {
        color[node] = c;
        int next = (c == 1) ? 2 : 1;
        for (int nb : adj[node]) {
            if (color[nb] == c) return false;
            if (color[nb] == 0 && !dfs(adj, color, nb, next))
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Problem07 p = new Problem07();
        System.out.println(p.isBipartitionPossible(4, new int[][]{{1,2},{1,3},{2,4}}));
        System.out.println(p.isBipartitionPossible(3, new int[][]{{1,2},{1,3},{2,3}}));
        System.out.println(p.isBipartitionPossible(5, new int[][]{{1,2},{2,3},{3,4},{4,5},{1,5}}));
    }
}
