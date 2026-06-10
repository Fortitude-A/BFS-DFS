/*
给你一个 m x n 的网格 grid。网格里的每个单元都代表一条街道。grid[i][j] 的街道可以是：

1 表示连接左单元格和右单元格的街道。
2 表示连接上单元格和下单元格的街道。
3 表示连接左单元格和下单元格的街道。
4 表示连接右单元格和下单元格的街道。
5 表示连接左单元格和上单元格的街道。
6 表示连接右单元格和上单元格的街道。
你最开始从左上角的单元格 (0,0) 开始出发，网格中的「有效路径」是指从左上方的单元格 (0,0) 开始、一直到右下方的 (m-1,n-1) 结束的路径。该路径必须只沿着街道走。
注意：你 不能 变更街道。
如果网格中存在有效的路径，则返回 true，否则返回 false 。

示例 1：
输入：grid = [[2,4,3],[6,5,2]]
输出：true
解释：如图所示，你可以从 (0, 0) 开始，访问网格中的所有单元格并到达 (m - 1, n - 1) 。
示例 2：
输入：grid = [[1,2,1],[1,2,1]]
输出：false
解释：如图所示，单元格 (0, 0) 上的街道没有与任何其他单元格上的街道相连，你只会停在 (0, 0) 处。
示例 3：
输入：grid = [[1,1,2]]
输出：false
解释：你会停在 (0, 1)，而且无法到达 (0, 2) 。
示例 4：
输入：grid = [[1,1,1,1,1,1,3]]
输出：true
示例 5：
输入：grid = [[2],[2],[2],[2],[2],[2],[6]]
输出：true
*/


// DFS方法
// public class 检查网格中是否存在有效路径 {
//    private static final int[][][] DIRS = {
//            {},
//            {{0, -1}, {0, 1}},  // 站在街道 1，可以往左或者往右
//            {{-1, 0}, {1, 0}},  // 站在街道 2，可以往上或者往下
//            {{0, -1}, {1, 0}},  // 站在街道 3，可以往左或者往下
//            {{0, 1}, {1, 0}},   // 站在街道 4，可以往右或者往下
//            {{0, -1}, {-1, 0}}, // 站在街道 5，可以往左或者往上
//            {{0, 1}, {-1, 0}},  // 站在街道 6，可以往右或者往上
//    };
//
//    public boolean hasValidPath(int[][] grid) {
//        int m = grid.length;
//        int n = grid[0].length;
//        boolean[][] vis = new boolean[m][n];
//        return dfs(0, 0, grid, vis);
//    }
//
//    private boolean dfs(int x, int y, int[][] grid, boolean[][] vis) {
//        int m = grid.length;
//        int n = grid[x].length;
//        if (x == m - 1 && y == n - 1) {
//            return true;
//        }
//        vis[x][y] = true; // 标记 (x, y) 访问过，从而避免重复访问
//        for (int[] d : DIRS[grid[x][y]]) { // 枚举下一步往哪走
//            int i = x + d[0];
//            int j = y + d[1];
//            if (0 <= i && i < m && 0 <= j && j < n && !vis[i][j] &&
//                    canConnect(grid[i][j], -d[0], -d[1]) && dfs(i, j, grid, vis)) {
//                //条件中有迭代的思想
//                return true;
//            }
//        }
//        return false;
//    }
//
//    // 判断街道 street 是否包含移动方向 (dx, dy)
//    private boolean canConnect(int street, int dx, int dy) {
//        int[][] ds = DIRS[street];
//        return ds[0][0] == dx && ds[0][1] == dy ||
//                ds[1][0] == dx && ds[1][1] == dy;
//    }
//}
import java.util.*;
//BFS方法
public class 检查网格中是否存在有效路径 {
    private static final int[][][] DIRS = {
            {},
            {{0, -1}, {0, 1}},
            {{-1, 0}, {1, 0}},
            {{0, -1}, {1, 0}},
            {{0, 1}, {1, 0}},
            {{0, -1}, {-1, 0}},
            {{0, 1}, {-1, 0}},
    };

    public boolean hasValidPath(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] vis = new boolean[m][n];
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{0, 0});
        vis[0][0] = true;

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int x = cur[0], y = cur[1];
            if (x == m - 1 && y == n - 1) return true;

            for (int[] d : DIRS[grid[x][y]]) {
                int i = x + d[0];
                int j = y + d[1];
                if (i >= 0 && i < m && j >= 0 && j < n && !vis[i][j]
                        && canConnect(grid[i][j], -d[0], -d[1])) {
                    vis[i][j] = true;
                    q.offer(new int[]{i, j});
                }
            }
        }
        return false;
    }

    private boolean canConnect(int street, int dx, int dy) {
        int[][] ds = DIRS[street];
        return (ds[0][0] == dx && ds[0][1] == dy) ||
                (ds[1][0] == dx && ds[1][1] == dy);
    }
}