import java.util.*;

class SummaryRanges {

    private TreeMap<Integer, int[]> map;

    public SummaryRanges() {
        map = new TreeMap<>();
    }

    public void addNum(int value) {
        if (map.containsKey(value)) {
            return;
        }

        Integer left = map.floorKey(value);
        Integer right = map.ceilingKey(value);

        if (left != null && right != null &&
            map.get(left)[1] + 1 == value &&
            right == value + 1) {

            map.get(left)[1] = map.get(right)[1];
            map.remove(right);

        } else if (left != null &&
                   map.get(left)[1] + 1 >= value) {

            map.get(left)[1] = Math.max(map.get(left)[1], value);

        } else if (right != null &&
                   right == value + 1) {

            int[] interval = map.remove(right);
            map.put(value, new int[]{value, interval[1]});

        } else {

            map.put(value, new int[]{value, value});
        }
    }

    public int[][] getIntervals() {
        return map.values().toArray(new int[map.size()][]);
    }
}