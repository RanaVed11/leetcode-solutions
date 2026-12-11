import java.util.*;

class Graph {
    private final List<int[]>[] graph;

    public Graph(int n, int[][] edges) {
        graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {
            graph[edge[0]].add(new int[]{edge[1], edge[2]});
        }
    }

    public void addEdge(int[] edge) {
        graph[edge[0]].add(new int[]{edge[1], edge[2]});
    }

    public int shortestPath(int node1, int node2) {
        int n = graph.length;
        int[] distance = new int[n];
        Arrays.fill(distance, Integer.MAX_VALUE);
        distance[node1] = 0;

        // Each entry: {distance so far, node}
        PriorityQueue<int[]> minHeap =
            new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        minHeap.offer(new int[]{0, node1});

        while (!minHeap.isEmpty()) {
            int[] current = minHeap.poll();
            int cost = current[0];
            int node = current[1];

            if (cost > distance[node]) continue;
            if (node == node2) return cost;

            for (int[] edge : graph[node]) {
                int nextNode = edge[0];
                int newCost = cost + edge[1];

                if (newCost < distance[nextNode]) {
                    distance[nextNode] = newCost;
                    minHeap.offer(new int[]{newCost, nextNode});
                }
            }
        }

        return -1;
    }
}