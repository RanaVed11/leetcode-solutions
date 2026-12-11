import java.util.*;

class Solution {
    public List<String> watchedVideosByFriends(
            List<List<String>> watchedVideos,
            int[][] friends,
            int id,
            int level) {

        int n = friends.length;
        boolean[] visited = new boolean[n];
        Queue<Integer> queue = new ArrayDeque<>();

        visited[id] = true;
        queue.offer(id);

        // BFS level by level; queue holds people exactly `level` steps away.
        for (int step = 0; step < level; step++) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                int person = queue.poll();

                for (int friend : friends[person]) {
                    if (!visited[friend]) {
                        visited[friend] = true;
                        queue.offer(friend);
                    }
                }
            }
        }

        // Count videos watched by people at the requested level.
        Map<String, Integer> frequency = new HashMap<>();
        for (int person : queue) {
            for (String video : watchedVideos.get(person)) {
                frequency.put(video, frequency.getOrDefault(video, 0) + 1);
            }
        }

        // Sort by frequency, then alphabetically.
        List<String> result = new ArrayList<>(frequency.keySet());
        result.sort((a, b) -> {
            int byFrequency = Integer.compare(frequency.get(a), frequency.get(b));
            return byFrequency != 0 ? byFrequency : a.compareTo(b);
        });

        return result;
    }
}