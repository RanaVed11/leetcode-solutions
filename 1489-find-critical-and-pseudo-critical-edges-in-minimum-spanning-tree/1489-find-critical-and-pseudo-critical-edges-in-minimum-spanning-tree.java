import java.util.*;

class Solution {
    private static class Edge {
        int u, v, weight, index;

        Edge(int u, int v, int weight, int index) {
            this.u = u;
            this.v = v;
            this.weight = weight;
            this.index = index;
        }
    }

    public List<List<Integer>> findCriticalAndPseudoCriticalEdges(
            int n, int[][] edges) {
        List<Edge> sorted = new ArrayList<>();

        for (int i = 0; i < edges.length; i++) {
            sorted.add(new Edge(edges[i][0], edges[i][1], edges[i][2], i));
        }

        sorted.sort(Comparator.comparingInt(e -> e.weight));

        int mstWeight = kruskal(n, sorted, -1, -1);
        List<Integer> critical = new ArrayList<>();
        List<Integer> pseudoCritical = new ArrayList<>();

        for (Edge edge : sorted) {
            // If the MST becomes heavier or disconnected without this edge,
            // the edge is critical.
            if (kruskal(n, sorted, edge.index, -1) > mstWeight) {
                critical.add(edge.index);
            } else if (kruskal(n, sorted, -1, edge.index) == mstWeight) {
                // If forcing this edge still allows an MST, it's pseudo-critical.
                pseudoCritical.add(edge.index);
            }
        }

        List<List<Integer>> result = new ArrayList<>();
        result.add(critical);
        result.add(pseudoCritical);
        return result;
    }

    private int kruskal(int n, List<Edge> edges, int banned, int forced) {
        DSU dsu = new DSU(n);
        int weight = 0;
        int used = 0;

        if (forced != -1) {
            for (Edge edge : edges) {
                if (edge.index == forced) {
                    dsu.union(edge.u, edge.v);
                    weight += edge.weight;
                    used++;
                    break;
                }
            }
        }

        for (Edge edge : edges) {
            if (edge.index == banned || edge.index == forced) continue;

            if (dsu.union(edge.u, edge.v)) {
                weight += edge.weight;
                used++;
            }
        }

        return used == n - 1 ? weight : Integer.MAX_VALUE;
    }

    private static class DSU {
        int[] parent;
        int[] rank;

        DSU(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) parent[i] = i;
        }

        int find(int x) {
            if (parent[x] != x) parent[x] = find(parent[x]);
            return parent[x];
        }

        boolean union(int a, int b) {
            int rootA = find(a);
            int rootB = find(b);

            if (rootA == rootB) return false;

            if (rank[rootA] < rank[rootB]) {
                parent[rootA] = rootB;
            } else if (rank[rootA] > rank[rootB]) {
                parent[rootB] = rootA;
            } else {
                parent[rootB] = rootA;
                rank[rootA]++;
            }

            return true;
        }
    }
}