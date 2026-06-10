# BFS-DFS
用Java语言实现BFS和DFS算法
BFS为广度优先搜索
DFS为深度优先搜索
我提供了两个具体的实现过程和我遇到的一个可以用两种方法来解的题目

-----------------------------------------------------

// BFS 代码模板
Queue<Integer> q = new LinkedList<>();
boolean[] visited = new boolean[n];

q.offer(起点);           // ① 起点入队
visited[起点] = true;

while (!q.isEmpty()) {   // ② 队列不空就一直搜
    int cur = q.poll();   // ③ 取出一个位置
    // 检查 cur 是不是目标，是就返回
    for (每个能走到的新位置 next) {
        if (!visited[next]) {
            q.offer(next);
            visited[next] = true;
        }
    }
}

骨架：
Queue + 标记数组

① 起点入队，标记
② 循环：
   从队列取出一个元素
   如果是目标 → 返回
   否则把所有能走的新位置入队并标记
③ 队列空了还没找到 → 返回失败

-----------------------------------------------------

// DFS 代码模版
public boolean dfs(int[][] grid, int x, int y, boolean[][] visited) {
    // 越界或撞墙或已走过
    if (x < 0 || x >= grid.length || y < 0 || y >= grid[0].length
            || grid[x][y] == 0 || visited[x][y]) {
        return false;
    }

    if (x == 目标行 && y == 目标列) return true;  // 到终点了

    visited[x][y] = true;  // 标记已走过

    // 向上、下、左、右四个方向继续走
    return dfs(grid, x - 1, y, visited)  // 上
        || dfs(grid, x + 1, y, visited)  // 下
        || dfs(grid, x, y - 1, visited)  // 左
        || dfs(grid, x, y + 1, visited); // 右
}

DFS 核心三步：
递归（自己调自己） + 标记数组（防重复）

void dfs(当前位置) {
    if (当前位置是终点) 返回成功
    
    标记当前位置为"已走过"
    
    for (每个能走的新位置) {
        if (新位置没走过) {
            dfs(新位置)    ← 继续往下走！
        }
    }
    
    到这里说明从当前位置走不通了
    return 失败
}