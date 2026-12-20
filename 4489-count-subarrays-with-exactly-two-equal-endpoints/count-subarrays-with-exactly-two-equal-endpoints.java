class Solution {
    public int countSubarrays(int[] nums) {
        Set<Integer> st = new HashSet<>();
        int ans = 0;
        for(int i = 0; i < nums.length; i++) {
            int elem = nums[i];
            if(st.contains(elem)) {
                ans++;
            }else {
                st.add(elem);
            }
        }
        return ans;
    }
}