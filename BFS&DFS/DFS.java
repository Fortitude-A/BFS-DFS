public class DFS {
    public static void main(String[] args) {
        // 同样地图：1=路 0=墙
        int[][] grid = {
                {1, 1, 0, 1},
                {0, 1, 0, 1},
                {1, 1, 1, 0},
                {1, 0, 1, 1}
        };
        boolean[][] visited = new boolean[4][4];
        boolean canReach = dfs(grid, 0, 0, 3, 3, visited);
        System.out.println("能否走到终点: " + canReach);  // true
    }

    public static boolean dfs(int[][] grid, int x, int y,
                              int ex, int ey, boolean[][] visited) {
        // ① 越界、撞墙、已走过 → 此路不通
        if (x < 0 || x >= grid.length || y < 0 || y >= grid[0].length
                || grid[x][y] == 0 || visited[x][y]) {
            return false;
        }

        // ② 到终点了
        if (x == ex && y == ey) return true;

        visited[x][y] = true;  // ③ 标记已走

        // ④ 向上、下、左、右四个方向"一条路走到黑"
        //    有一个方向走通了就返回 true
        return dfs(grid, x - 1, y, ex, ey, visited)  // 上
                || dfs(grid, x + 1, y, ex, ey, visited)  // 下
                || dfs(grid, x, y - 1, ex, ey, visited)  // 左
                || dfs(grid, x, y + 1, ex, ey, visited); // 右
    }
}
