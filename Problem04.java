public class Problem04 { // number of provinces
    public int findProvinceNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean[] vis = new boolean[n];
        int groups = 0;
        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                groups++;
                dfs(i, vis, isConnected);
            }
        }
        return groups;
    }

    private void dfs(int i, boolean[] vis, int[][] mat) {
        vis[i] = true;
        for (int j = 0; j < mat[i].length; j++) {
            if (mat[i][j] == 1 && !vis[j])
                dfs(j, vis, mat);
        }
    }

    public static void main(String[] args) {
        Problem04 p = new Problem04();
        System.out.println(p.findProvinceNum(new int[][]{{1,1,0},{1,1,0},{0,0,1}}));
        System.out.println(p.findProvinceNum(new int[][]{{1,0,0},{0,1,0},{0,0,1}}));
        System.out.println(p.findProvinceNum(new int[][]{{1,1,1},{1,1,1},{1,1,1}}));
    }
}
