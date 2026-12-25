class Solution {
    public int[] leftRightDifference(int[] nums) {
        int[] ans = new int[nums.length];
        int lSum = 0, tSum = 0;
        for(int i=0; i<nums.length; i++) {
            tSum += nums[i];
        }
        for(int i=0; i<nums.length; i++) {
            int rSum = tSum - lSum - nums[i];
            ans[i] = Math.abs(lSum - rSum);
            lSum = lSum + nums[i];
        }
        return ans; 
    }
}