public class Problem03 {
    public int findJudge(int n, int[][] trust) {
        int[] out = new int[n + 1];
        int[] in  = new int[n + 1];
        for (int[] t : trust) {
            out[t[0]]++;
            in[t[1]]++;
        }
        for (int i = 1; i <= n; i++) {
            if (out[i] == 0 && in[i] == n - 1)
                return i;
        }
        return -1;
    }

    public static void main(String[] args) {
        Problem03 p = new Problem03();
        System.out.println(p.findJudge(2, new int[][]{{1,2}}));
        System.out.println(p.findJudge(3, new int[][]{{1,3},{2,3}}));
        System.out.println(p.findJudge(3, new int[][]{{1,3},{2,3},{3,1}}));
        System.out.println(p.findJudge(1, new int[][]{}));
    }
}
