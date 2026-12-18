
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] p = new long[n + 1];
        long[] c = new long[n + 1];

        for (int i = 0; i < n; i++) {
            p[i + 1] = p[i] + nums[i];
            c[i + 1] = c[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        long INF = Long.MAX_VALUE / 4;

        for (int i = 1; i < n; i++) {
            dp[i] = INF;

            for (int j = 0; j < i; j++) {
                long current = dp[j]
                        + p[i] * (c[i] - c[j])
                        + (long) k * (c[n] - c[i]);

                dp[i] = Math.min(dp[i], current);
            }
        }

        dp[n] = INF;

        for (int j = 0; j < n; j++) {
            long current = dp[j]
                    + p[n] * (c[n] - c[j]);

            dp[n] = Math.min(dp[n], current);
        }

        return dp[n] + (long) k * c[n];
    }
}
