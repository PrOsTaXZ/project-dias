public class Problem01 {
    public int findChampion(int n, int[][] edges) {
        int[] indegree = new int[n];
        for (int i = 0; i < edges.length; i++)
            indegree[edges[i][1]]++;
        int champ = -1;
        int zeros = 0;
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                champ = i;
                zeros++;
            }
        }
        if (zeros != 1) return -1;
        return champ;
    }

    public static void main(String[] args) {
        Problem01 p = new Problem01();
        System.out.println(p.findChampion(3, new int[][]{{0,1},{1,2}}));
        System.out.println(p.findChampion(4, new int[][]{{0,2},{1,3},{1,2}}));
        System.out.println(p.findChampion(1, new int[][]{}));
    }
}
