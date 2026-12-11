import java.util.*;

class Solution {
    public int[] shortestAlternatingPaths(
            int n, int[][] redEdges, int[][] blueEdges) {

        // adj[node][0] = red neighbors, adj[node][1] = blue neighbors
        List<Integer>[][] adj = new ArrayList[n][2];

        for (int i = 0; i < n; i++) {
            adj[i][0] = new ArrayList<>();
            adj[i][1] = new ArrayList<>();
        }

        for (int[] edge : redEdges) {
            adj[edge[0]][0].add(edge[1]);
        }
        for (int[] edge : blueEdges) {
            adj[edge[0]][1].add(edge[1]);
        }

        int[] answer = new int[n];
        Arrays.fill(answer, -1);
        answer[0] = 0;

        // visited[node][color] means we reached node after using this color.
        boolean[][] visited = new boolean[n][2];
        Queue<int[]> queue = new ArrayDeque<>();

        // Start as if we arrived via either color, allowing either first edge.
        queue.offer(new int[]{0, 0}); // Last color red
        queue.offer(new int[]{0, 1}); // Last color blue
        visited[0][0] = true;
        visited[0][1] = true;

        int distance = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            distance++;

            for (int i = 0; i < size; i++) {
                int[] state = queue.poll();
                int node = state[0];
                int lastColor = state[1];
                int nextColor = 1 - lastColor;

                for (int neighbor : adj[node][nextColor]) {
                    if (!visited[neighbor][nextColor]) {
                        visited[neighbor][nextColor] = true;
                        queue.offer(new int[]{neighbor, nextColor});

                        if (answer[neighbor] == -1) {
                            answer[neighbor] = distance;
                        }
                    }
                }
            }
        }

        return answer;
    }
}