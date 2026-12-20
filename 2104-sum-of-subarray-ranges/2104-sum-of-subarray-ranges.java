class Solution {
    public long subArrayRanges(int[] nums) {
        long ans = 0;

        for (int i = 0; i < nums.length; i++) {
            int mn = nums[i];
            int mx = nums[i];

            for (int j = i; j < nums.length; j++) {
                mn = Math.min(mn, nums[j]);
                mx = Math.max(mx, nums[j]);

                ans += (long) mx - mn;
            }
        }

        return ans;
    }
}