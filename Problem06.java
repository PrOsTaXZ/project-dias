import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Problem06 {
    public List<Integer> remainingMethods(int n, int k, int[][] invocations) {
        ArrayList<Integer>[] adj = new ArrayList[n];
        for (int i = 0; i < n; i++)
            adj[i] = new ArrayList<>();
        for (int[] e : invocations)
            adj[e[0]].add(e[1]);

        boolean[] bad = new boolean[n];
        Queue<Integer> q = new LinkedList<>();
        q.offer(k);
        bad[k] = true;
        while (!q.isEmpty()) {
            int cur = q.poll();
            for (int next : adj[cur]) {
                if (!bad[next]) {
                    bad[next] = true;
                    q.offer(next);
                }
            }
        }

        for (int[] e : invocations) {
            if (!bad[e[0]] && bad[e[1]]) {
                List<Integer> all = new ArrayList<>();
                for (int i = 0; i < n; i++) all.add(i);
                return all;
            }
        }

        List<Integer> safe = new ArrayList<>();
        for (int i = 0; i < n; i++)
            if (!bad[i]) safe.add(i);
        return safe;
    }

    public static void main(String[] args) {
        Problem06 p = new Problem06();
        System.out.println(p.remainingMethods(4, 1, new int[][]{{1,2},{0,1},{3,2}}));
        System.out.println(p.remainingMethods(5, 0, new int[][]{{1,2},{0,2},{0,1},{3,4}}));
        System.out.println(p.remainingMethods(3, 2, new int[][]{{1,2},{0,1},{2,0}}));
    }
}
