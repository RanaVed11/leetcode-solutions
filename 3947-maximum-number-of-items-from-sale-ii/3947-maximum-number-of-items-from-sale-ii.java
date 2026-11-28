import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        // cnt[f] = number of items with factor f
        int[] cnt = new int[n + 1];
        for (int[] it : items) cnt[it[0]]++;

        // multiples[f] = number of items whose factor is a multiple of f
        long[] multiples = new long[n + 1];
        for (int f = 1; f <= n; f++) {
            for (int m = f; m <= n; m += f) multiples[f] += cnt[m];
        }

        long pmin = Long.MAX_VALUE;
        long[][] arr = new long[n][2]; // {price, d}
        for (int i = 0; i < n; i++) {
            arr[i][0] = items[i][1];
            arr[i][1] = multiples[items[i][0]] - 1; // exclude itself
            pmin = Math.min(pmin, arr[i][0]);
        }

        Arrays.sort(arr, (a, b) -> Long.compare(a[0], b[0]));

        long rem = budget;
        long total = 0;
        for (int i = 0; i < n; i++) {
            long p = arr[i][0], d = arr[i][1];
            if (p >= 2 * pmin) break;       // no longer beneficial
            if (d == 0) continue;
            long take = Math.min(d, rem / p);
            rem -= take * p;
            total += 2 * take;
            if (take < d) break;            // can't afford more of anything pricier
        }

        total += rem / pmin;                // leftover budget on cheapest item
        return (int) total;
    }
}