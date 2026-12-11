import java.util.*;

class Solution {
    private static final long INF = Long.MAX_VALUE / 4;

    public long minimumWeight(
            int n, int[][] edges, int src1, int src2, int dest) {

        List<int[]>[] graph = createGraph(n);
        List<int[]>[] reverseGraph = createGraph(n);

        for (int[] edge : edges) {
            int from = edge[0];
            int to = edge[1];
            int weight = edge[2];

            graph[from].add(new int[]{to, weight});
            reverseGraph[to].add(new int[]{from, weight});
        }

        long[] dist1 = dijkstra(graph, src1);
        long[] dist2 = dijkstra(graph, src2);
        long[] distToDest = dijkstra(reverseGraph, dest);

        long answer = INF;

        for (int node = 0; node < n; node++) {
            if (dist1[node] == INF ||
                dist2[node] == INF ||
                distToDest[node] == INF) {
                continue;
            }

            answer = Math.min(
                answer,
                dist1[node] + dist2[node] + distToDest[node]
            );
        }

        return answer == INF ? -1 : answer;
    }

    private List<int[]>[] createGraph(int n) {
        List<int[]>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }
        return graph;
    }

    private long[] dijkstra(List<int[]>[] graph, int start) {
        int n = graph.length;
        long[] dist = new long[n];
        Arrays.fill(dist, INF);
        dist[start] = 0;

        // Each heap entry is {distance, node}.
        PriorityQueue<long[]> heap =
            new PriorityQueue<>(Comparator.comparingLong(a -> a[0]));
        heap.offer(new long[]{0, start});

        while (!heap.isEmpty()) {
            long[] current = heap.poll();
            long distance = current[0];
            int node = (int) current[1];

            if (distance > dist[node]) continue;

            for (int[] edge : graph[node]) {
                int next = edge[0];
                long newDistance = distance + edge[1];

                if (newDistance < dist[next]) {
                    dist[next] = newDistance;
                    heap.offer(new long[]{newDistance, next});
                }
            }
        }

        return dist;
    }
}