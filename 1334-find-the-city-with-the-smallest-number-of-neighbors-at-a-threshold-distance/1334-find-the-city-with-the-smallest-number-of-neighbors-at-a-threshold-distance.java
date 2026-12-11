class Solution {
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        final int INF = 1_000_000_000;
        int[][] dist = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                dist[i][j] = (i == j) ? 0 : INF;
            }
        }

        // Roads are bidirectional.
        for (int[] edge : edges) {
            int from = edge[0];
            int to = edge[1];
            int weight = edge[2];

            dist[from][to] = weight;
            dist[to][from] = weight;
        }

        // Try every city as an intermediate point.
        for (int mid = 0; mid < n; mid++) {
            for (int from = 0; from < n; from++) {
                for (int to = 0; to < n; to++) {
                    if (dist[from][mid] != INF && dist[mid][to] != INF) {
                        dist[from][to] = Math.min(
                            dist[from][to],
                            dist[from][mid] + dist[mid][to]
                        );
                    }
                }
            }
        }

        int bestCity = -1;
        int fewestNeighbors = Integer.MAX_VALUE;

        for (int city = 0; city < n; city++) {
            int count = 0;

            for (int other = 0; other < n; other++) {
                if (other != city && dist[city][other] <= distanceThreshold) {
                    count++;
                }
            }

            // <= selects the larger city index when counts tie.
            if (count <= fewestNeighbors) {
                fewestNeighbors = count;
                bestCity = city;
            }
        }

        return bestCity;
    }
}