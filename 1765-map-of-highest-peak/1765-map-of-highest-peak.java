import java.util.*;

class Solution {
    public int[][] highestPeak(int[][] isWater) {
        int rows = isWater.length;
        int cols = isWater[0].length;

        int[][] height = new int[rows][cols];
        Queue<int[]> queue = new ArrayDeque<>();

        // Water cells are the BFS sources.
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (isWater[r][c] == 1) {
                    height[r][c] = 0;
                    queue.offer(new int[]{r, c});
                } else {
                    height[r][c] = -1; // Not visited yet.
                }
            }
        }

        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            int r = cell[0];
            int c = cell[1];

            for (int[] direction : directions) {
                int nr = r + direction[0];
                int nc = c + direction[1];

                if (nr >= 0 && nr < rows &&
                    nc >= 0 && nc < cols &&
                    height[nr][nc] == -1) {

                    height[nr][nc] = height[r][c] + 1;
                    queue.offer(new int[]{nr, nc});
                }
            }
        }

        return height;
    }
}