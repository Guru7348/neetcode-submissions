class Solution {
    public int rob(int[] nums) {
        int[] dp = new int[nums.length];
        Arrays.fill(dp,-1);
        return recurse(nums,0,dp);
    }
    int recurse(int[] nums,int index,int[] dp){
        if(index >= nums.length) return 0;
        if(dp[index] != -1) return dp[index];
        int max1=0,max2=0;
        max1=nums[index] + recurse(nums,index+2,dp);
        max2=recurse(nums,index+1,dp);
        return dp[index] = Math.max(max1,max2);
    }
}
