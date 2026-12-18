class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefixNums = new long[n + 1];
        long[] suffixCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
        }

        for (int i = n - 1; i >= 0; i--) {
            suffixCost[i] = suffixCost[i + 1] + cost[i];
        }

        long[] dp = new long[n + 1];

        java.util.Arrays.fill(dp, Long.MAX_VALUE / 2);

        dp[n] = 0;

        for (int i = n - 1; i >= 0; i--) {
            long sumCost = 0;

            for (int j = i; j < n; j++) {
                sumCost += cost[j];

                long current = (prefixNums[j + 1] + k) * sumCost;

                long remaining = dp[j + 1] + (long) k * suffixCost[j + 1];

                dp[i] = Math.min(dp[i], current + remaining);
            }
        }

        return dp[0];
    }
}