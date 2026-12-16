class Solution {
    public int maxSubArray(int[] nums) {
        int subsetSum = nums[0];
        int maxSum = nums[0];

        for (int i = 1; i < nums.length; i++) {
            subsetSum = Math.max(nums[i], subsetSum + nums[i]);
            maxSum = Math.max(maxSum, subsetSum);
        }

        return maxSum;
    }
}