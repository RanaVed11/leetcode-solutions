import java.util.Arrays;

class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE);

        dp[n] = 0;

        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                long segmentCost = prefixNums[j + 1]
                        * (prefixCost[j + 1] - prefixCost[i]);

                long extraCost = (long) k
                        * (prefixCost[n] - prefixCost[i]);

                dp[i] = Math.min(dp[i],
                        segmentCost + extraCost + dp[j + 1]);
            }
        }

        return dp[0];
    }
}