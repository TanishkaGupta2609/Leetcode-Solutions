class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        long totalCostSum = prefixCost[n];
        long[] dp = new long[n + 1];

        for (int l = n - 1; l >= 0; l--) {
            long minCost = Long.MAX_VALUE;
            long suffixCost = totalCostSum - prefixCost[l];

            for (int r = l; r < n; r++) {
                long subCost = prefixCost[r + 1] - prefixCost[l];
                long current = prefixNums[r + 1] * subCost + dp[r + 1];
                minCost = Math.min(minCost, current);
            }

            dp[l] = minCost + (long) k * suffixCost;
        }

        return dp[0];
    }
}