class Solution {
    public double extremumRatioSum(int[] nums) {
        double ans = 0;
        for(int i = 0; i < nums.length; i++) {
            double mx = nums[i], mn = nums[i];
            for(int j = i; j < nums.length; j++) {
                mx = Math.max(mx, nums[j]);
                mn = Math.min(mn, nums[j]);
                ans = ans + (mx / mn);
            }
        }
        return ans;
    }
}