import java.util.*;

class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<int[]>[] graph = new ArrayList[n + 1];

        for (int i = 1; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] edge : times) {
            graph[edge[0]].add(new int[]{edge[1], edge[2]});
        }

        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;

        // Each entry is {time so far, node}.
        PriorityQueue<int[]> minHeap =
            new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        minHeap.offer(new int[]{0, k});

        while (!minHeap.isEmpty()) {
            int[] current = minHeap.poll();
            int time = current[0];
            int node = current[1];

            // Ignore outdated heap entries.
            if (time > dist[node]) continue;

            for (int[] edge : graph[node]) {
                int nextNode = edge[0];
                int travelTime = edge[1];
                int newTime = time + travelTime;

                if (newTime < dist[nextNode]) {
                    dist[nextNode] = newTime;
                    minHeap.offer(new int[]{newTime, nextNode});
                }
            }
        }

        int answer = 0;
        for (int node = 1; node <= n; node++) {
            if (dist[node] == Integer.MAX_VALUE) return -1;
            answer = Math.max(answer, dist[node]);
        }

        return answer;
    }
}