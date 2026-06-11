# BFS-DFS

<p align="center">
  <img src="https://img.shields.io/badge/Language-Java-orange.svg" alt="Language: Java">
  <img src="https://img.shields.io/badge/Algorithm-BFS%20%26%20DFS-blue.svg" alt="Algorithm: BFS & DFS">
</p>

> 用 Java 语言实现 BFS（广度优先搜索）和 DFS（深度优先搜索）算法，包含两个基础迷宫寻路示例以及一道可同时用 BFS/DFS 求解的 LeetCode 题目。

---

## 目录

- [算法概述](#算法概述)
- [BFS — 广度优先搜索](#bfs--广度优先搜索)
  - [核心思想](#bfs-核心思想)
  - [代码实现](#bfs-代码实现)
  - [运行过程模拟](#bfs-运行过程模拟)
- [DFS — 深度优先搜索](#dfs--深度优先搜索)
  - [核心思想](#dfs-核心思想)
  - [代码实现](#dfs-代码实现)
  - [运行过程模拟](#dfs-运行过程模拟)
- [LeetCode 1391：检查网格中是否存在有效路径](#leetcode-1391检查网格中是否存在有效路径)
  - [题目描述](#题目描述)
  - [BFS 解法](#bfs-解法)
  - [DFS 解法（注释中保留）](#dfs-解法注释中保留)
- [BFS vs DFS 对比](#bfs-vs-dfs-对比)
- [复杂度分析](#复杂度分析)
- [应用场景](#应用场景)
- [项目结构](#项目结构)
- [如何运行](#如何运行)

---

## 算法概述

| | BFS（广度优先搜索） | DFS（深度优先搜索） |
|---|---|---|
| **数据结构** | 队列（Queue） | 栈 / 递归 |
| **遍历方式** | 层层扩散，逐层访问 | 一条路走到黑，再回溯 |
| **适用场景** | 最短路径、层序遍历 | 连通性判断、拓扑排序、全排列 |
| **空间开销** | 较大（存储整层节点） | 较小（仅存递归栈） |
| **是否保证最短路径** | ✅ 是（无权图） | ❌ 不保证 |

---

## BFS — 广度优先搜索

### BFS 核心思想

BFS 就像「水波纹扩散」——从起点出发，先走完所有距离为 1 的节点，再走完距离为 2 的节点，以此类推。

**算法步骤：**

1. 将起点加入队列，标记为已访问。
2. 从队列头部取出一个节点。
3. 检查是否为终点，若是则结束。
4. 将该节点的所有未访问邻居加入队列尾部，标记为已访问。
5. 重复步骤 2~4，直到队列为空。

### BFS 代码实现

```java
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
```

### BFS 运行过程模拟

对于地图：
```
[1, 1, 0, 1]
[0, 1, 0, 1]
[1, 1, 1, 0]
[1, 0, 1, 1]
```

从 `(0,0)` 到 `(3,3)`，BFS 逐层扩散：

```
起点 (0,0)
第1步 → 可以走到 (0,1)
第2步 → (0,1) 走到 (1,1)
第3步 → (1,1) 走到 (2,1)、(2,2)
第4步 → (2,1) 走到 (3,1)；(2,2) 走到 (3,2)
第5步 → (3,2) 走到 (3,3) ✅ 到终点了！
最短步数: 5步
```

**关键点：** BFS 第一次到达终点时的步数，一定是最短步数。

---

## DFS — 深度优先搜索

### DFS 核心思想

DFS 就像「走迷宫一根筋」——选择一个方向一直走下去，走不通了再回头换方向。

**算法步骤：**

1. 检查当前位置是否越界、撞墙或已访问，若是则返回 `false`。
2. 检查是否到达终点，若是则返回 `true`。
3. 标记当前位置为已访问。
4. 递归地向四个方向搜索，任一方向成功即返回 `true`。
5. 所有方向都失败则回溯。

### DFS 代码实现

```java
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
```

### DFS 运行过程模拟

```
dfs(0,0) → 向上越界 false
         → 向下 (1,0) 是墙 false
         → 向左越界 false
         → 向右 (0,1) 可行 ✓
          dfs(0,1) → 向上越界
                   → 向下 (1,1) 可行 ✓
                    dfs(1,1) → 向下 (2,1) 可行 ✓
                     dfs(2,1) → 向左 (2,0) 可行 ✓
                      dfs(2,0) → 向下 (3,0) 可行 ✓
                       dfs(3,0) → 向右 (3,1) 是墙 false
                                → 向下越界
                                → 向左越界
                                → 向上 (2,0) 已走过 false
                                → 此路不通，回溯到 (2,0)
                     ...回溯到 (2,1) → 向右 (2,2) 可行 ✓
                      ...最终到达 (3,3) → return true
```

DFS 找到的路径不一定是最短的，但能高效判断**是否可达**。

---

## LeetCode 1391：检查网格中是否存在有效路径

### 题目描述

给你一个 `m × n` 的网格，每个格子代表一条有特定方向的街道：

| 街道编号 | 连接方向 |
|:---:|---|
| 1 | 左 ↔ 右 |
| 2 | 上 ↔ 下 |
| 3 | 左 ↔ 下 |
| 4 | 右 ↔ 下 |
| 5 | 左 ↔ 上 |
| 6 | 右 ↔ 上 |

判断能否从 `(0,0)` 走到 `(m-1, n-1)`，只能沿着街道的方向走，**不能变更街道**。

**核心难点：** 不仅要考虑当前格子能往哪走，还要判断目标格子是否能「接住」你——即需要双向验证街道是否连通。

### BFS 解法

```java
import java.util.*;

public class 检查网格中是否存在有效路径 {
    private static final int[][][] DIRS = {
            {},                               // 占位
            {{0, -1}, {0, 1}},                // 街道 1：左、右
            {{-1, 0}, {1, 0}},                // 街道 2：上、下
            {{0, -1}, {1, 0}},                // 街道 3：左、下
            {{0, 1}, {1, 0}},                 // 街道 4：右、下
            {{0, -1}, {-1, 0}},               // 街道 5：左、上
            {{0, 1}, {-1, 0}},                // 街道 6：右、上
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
                    // canConnect 检查目标街道是否能反向连接
                    vis[i][j] = true;
                    q.offer(new int[]{i, j});
                }
            }
        }
        return false;
    }

    // 判断街道 street 是否包含移动方向 (dx, dy)
    private boolean canConnect(int street, int dx, int dy) {
        int[][] ds = DIRS[street];
        return (ds[0][0] == dx && ds[0][1] == dy) ||
                (ds[1][0] == dx && ds[1][1] == dy);
    }
}
```

**关键设计 —— `canConnect` 双向验证：**

当你从格子 A 走到格子 B 时，位移方向是 `(dx, dy)`。站在格子 B 的角度，A 相对于 B 的方向是 `(-dx, -dy)`。所以需要判断格子 B 是否包含反方向 `(-dx, -dy)`，即 B 的街道能否「接住」从 A 来的路径。

### DFS 解法（注释中保留）

源文件中同时保留了 DFS 的解法（被注释掉），核心逻辑与 BFS 一致，区别仅在于使用递归替代队列进行遍历。

---

## BFS vs DFS 对比

| 维度 | BFS | DFS |
|---|---|---|
| **数据结构** | `Queue`（队列） | 递归栈 / `Stack` |
| **遍历顺序** | 逐层扩散 | 深度优先，回溯 |
| **最短路径** | ✅ 保证（无权图） | ❌ 不保证 |
| **空间复杂度** | O(N) — 存储整层 | O(H) — 递归深度 H |
| **适用问题** | 最短步数、层序遍历、社交网络中 N 度好友 | 连通性判断、拓扑排序、括号生成、N 皇后 |
| **实现难度** | 中等 | 简单（递归很直观） |
| **是否可能栈溢出** | 不会（堆空间） | 递归过深可能 StackOverflow |

---

## 复杂度分析

| 算法 | 时间复杂度 | 空间复杂度 |
|---|---|---|
| BFS | O(V + E) | O(V) |
| DFS | O(V + E) | O(V) |

- **V**：图中顶点数（网格中为 `行数 × 列数`）
- **E**：图中边数
- BFS 需要队列存储当前层节点，空间较大
- DFS 仅需存储递归调用栈，空间通常更小，但最坏情况下也可能达到 O(V)

---

## 应用场景

### BFS 典型应用

- 🗺️ **迷宫最短路径**：如本项目的 BFS.java
- 🌐 **社交网络**：查找 N 度好友关系
- 🧩 **拼图 / 滑块问题**：如八数码问题求最小步数
- 📡 **网络广播**：路由跳数计算

### DFS 典型应用

- 🔗 **连通性检测**：如本项目的 DFS.java 和 LeetCode 1391
- 🌲 **树的遍历**：前序 / 中序 / 后序遍历
- 🧠 **回溯问题**：N 皇后、数独、全排列、组合
- 📂 **文件系统遍历**：递归扫描目录
- 🔄 **拓扑排序**：DFS 后序遍历取反

---

## 项目结构

```
BFS-DFS/
├── README.md                  # 本文件
├── BFS&DFS/
│   ├── BFS.java               # BFS 迷宫最短路径示例
│   ├── DFS.java               # DFS 迷宫连通性示例
│   └── 检查网格中是否存在有效路径.java  # LeetCode 1391（BFS + DFS）
```

---

## 如何运行

1. 确保已安装 JDK 8+。
2. 克隆项目：
   ```bash
   git clone https://github.com/your-username/BFS-DFS.git
   cd BFS-DFS
   ```
3. 编译并运行 BFS 示例：
   ```bash
   javac BFS\&DFS/BFS.java
   java BFS
   # 输出: 最短步数: 6
   ```
4. 编译并运行 DFS 示例：
   ```bash
   javac BFS\&DFS/DFS.java
   java DFS
   # 输出: 能否走到终点: true
   ```

---

<p align="center">⭐ 如果这个项目对你有帮助，欢迎给个 Star！</p>
