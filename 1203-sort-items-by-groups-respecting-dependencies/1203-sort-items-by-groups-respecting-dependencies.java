import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        for (int i = 0; i < n; i++)
            itemGraph.add(new ArrayList<>());

        for (int i = 0; i < m; i++)
            groupGraph.add(new ArrayList<>());

        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

                if (group[i] != group[prev]) {
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        List<Integer> itemOrder =
            topoSort(itemGraph, itemIndegree, n);

        List<Integer> groupOrder =
            topoSort(groupGraph, groupIndegree, m);

        if (itemOrder.size() != n ||
            groupOrder.size() != m) {
            return new int[0];
        }

        List<List<Integer>> orderedGroups = new ArrayList<>();

        for (int i = 0; i < m; i++)
            orderedGroups.add(new ArrayList<>());

        for (int item : itemOrder) {
            orderedGroups.get(group[item]).add(item);
        }

        int[] ans = new int[n];
        int index = 0;

        for (int g : groupOrder) {
            for (int item : orderedGroups.get(g)) {
                ans[index++] = item;
            }
        }

        return ans;
    }

    private List<Integer> topoSort(
        List<List<Integer>> graph,
        int[] indegree,
        int size) {

        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0)
                queue.offer(i);
        }

        List<Integer> result = new ArrayList<>();

        while (!queue.isEmpty()) {
            int node = queue.poll();
            result.add(node);

            for (int next : graph.get(node)) {
                indegree[next]--;

                if (indegree[next] == 0)
                    queue.offer(next);
            }
        }

        return result;
    }
}