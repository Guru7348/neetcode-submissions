class Solution {
    public boolean canJump(int[] nums) {
        if(nums.length==1) return true;
        int size = nums.length;
        int i = size-2;
        int j = size-1;
        while(i>=0){
            if(i==0){
                return (nums[i] >= (j-i)) ? true : false;
            }
            if(nums[i]>=(j-i)){
                j=i;
            }
            i--;  
        }
        return false;
    }
}
