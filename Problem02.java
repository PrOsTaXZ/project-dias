public class Problem02 {
    public int findCenter(int[][] edges) {
        int u = edges[0][0], v = edges[0][1];
        int x = edges[1][0], y = edges[1][1];
        if (u == x || u == y) return u;
        return v;
    }

    public static void main(String[] args) {
        Problem02 p = new Problem02();
        System.out.println(p.findCenter(new int[][]{{1,2},{2,3},{4,2}}));
        System.out.println(p.findCenter(new int[][]{{1,2},{5,1},{1,3},{1,4}}));
    }
}
