class Solution {
    public int countPyramids(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[][] down = new int[rows][cols];
        int[][] up = new int[rows][cols];
        int total = 0;

        // Largest downward pyramid with each cell as its apex.
        for (int r = rows - 1; r >= 0; r--) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1) {
                    down[r][c] = 1;
                    if (r + 1 < rows && c > 0 && c + 1 < cols) {
                        down[r][c] += Math.min(
                            down[r + 1][c - 1],
                            Math.min(down[r + 1][c], down[r + 1][c + 1])
                        );
                    }
                    total += down[r][c] - 1;
                }
            }
        }

        // Largest upward pyramid with each cell as its apex.
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1) {
                    up[r][c] = 1;
                    if (r > 0 && c > 0 && c + 1 < cols) {
                        up[r][c] += Math.min(
                            up[r - 1][c - 1],
                            Math.min(up[r - 1][c], up[r - 1][c + 1])
                        );
                    }
                    total += up[r][c] - 1;
                }
            }
        }

        return total;
    }
}