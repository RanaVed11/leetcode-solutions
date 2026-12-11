import java.util.*;

class Solution {
    public int numBusesToDestination(int[][] routes, int source, int target) {
        if (source == target) return 0;

        // For each stop, store the bus routes that visit it.
        Map<Integer, List<Integer>> stopToRoutes = new HashMap<>();

        for (int route = 0; route < routes.length; route++) {
            for (int stop : routes[route]) {
                stopToRoutes
                    .computeIfAbsent(stop, key -> new ArrayList<>())
                    .add(route);
            }
        }

        Queue<Integer> queue = new ArrayDeque<>();
        Set<Integer> visitedStops = new HashSet<>();
        boolean[] visitedRoutes = new boolean[routes.length];

        queue.offer(source);
        visitedStops.add(source);

        int busesTaken = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            busesTaken++;

            for (int i = 0; i < size; i++) {
                int stop = queue.poll();

                for (int route : stopToRoutes.getOrDefault(
                        stop, Collections.emptyList())) {

                    if (visitedRoutes[route]) continue;
                    visitedRoutes[route] = true;

                    for (int nextStop : routes[route]) {
                        if (nextStop == target) return busesTaken;

                        if (visitedStops.add(nextStop)) {
                            queue.offer(nextStop);
                        }
                    }
                }
            }
        }

        return -1;
    }
}