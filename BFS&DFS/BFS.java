import java.util.LinkedList;
import java.util.Queue;

public class BFS {
    public static void main(String[] args) {
        // 地图：1=路 0=墙
        int[][] grid = {
                {1, 1, 0, 1},
                {0, 1, 0, 1},
                {1, 1, 1, 0},
                {1, 0, 1, 1}
        };
        // 从 (0,0) 走到 (3,3)
        int result = bfs(grid, 0, 0, 3, 3);
        System.out.println("最短步数: " + result);  // 输出: 6
    }

    public static int bfs(int[][] grid, int sx, int sy, int ex, int ey) {
        int rows = grid.length, cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];
        // 上下左右四个方向
        int[][] dirs = {{-1,0}, {1,0}, {0,-1}, {0,1}};

        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{sx, sy});   // ① 起点入队
        visited[sx][sy] = true;

        int steps = 0;
        while (!queue.isEmpty()) {
            int size = queue.size();       // 当前层的节点数
            for (int i = 0; i < size; i++) {
                int[] cur = queue.poll();  // ② 取出一个位置
                int x = cur[0], y = cur[1];

                if (x == ex && y == ey) return steps;  // 到终点了

                for (int[] d : dirs) {     // ③ 上下左右扩散
                    int nx = x + d[0], ny = y + d[1];
                    if (nx >= 0 && nx < rows && ny >= 0 && ny < cols
                            && grid[nx][ny] == 1 && !visited[nx][ny]) {
                        visited[nx][ny] = true;
                        queue.offer(new int[]{nx, ny});
                    }
                }
            }
            steps++;  // 每走完一层，步数+1
        }
        return -1;  // 走不到终点
    }
}

/*
起点 (0,0)
第1步 → 可以走到 (0,1)
第2步 → (0,1) 走到 (1,1)
第3步 → (1,1) 走到 (2,1)、(2,2)
第4步 → (2,1) 走到 (3,1)；(2,2) 走到 (2,1)已走过、(3,2)
第5步 → (3,1) 走到 (3,2)已走过；(3,2) 走到 (3,3)✅ 到终点了！
最短步数: 5步
 */