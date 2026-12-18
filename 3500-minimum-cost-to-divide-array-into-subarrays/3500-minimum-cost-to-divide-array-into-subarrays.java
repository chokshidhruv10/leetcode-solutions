class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefix_sum = new long[n+1];
        long[] cost_sum = new long[n+1];
        for (int i = 1; i <= n; i++) {
            prefix_sum[i] = prefix_sum[i - 1] + nums[i - 1];
            cost_sum[i] = cost_sum[i - 1] + cost[i - 1];
        }
        long[] dp = new long[n+1];
        for(int i = 1;i<=n;i++){
            dp[i]=Long.MAX_VALUE;
            for(int j = 0;j<i;j++){
                long v = dp[j] + prefix_sum[i] * (cost_sum[i] - cost_sum[j]) + (long) k * (cost_sum[n] - cost_sum[j]);
                dp[i] = Math.min(dp[i], v);
            }
        }
        return dp[n];
    }
}