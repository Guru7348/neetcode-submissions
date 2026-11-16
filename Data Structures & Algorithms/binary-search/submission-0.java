class Solution {
    public int search(int[] nums, int target) {
        if(nums == null || nums.length == 0) return -1;
        return binarySearch(0,nums.length-1,target,nums);
    }

    public int binarySearch(int low,int high,int target,int[] nums){
        if (low > high) return -1;
        int mid = (high - low)/2 + low;
        if(target == nums[mid]) return mid;
        if(target < nums[mid]) return binarySearch(low,mid-1,target,nums);
        if(target > nums[mid]) return binarySearch(mid+1,high,target,nums);
        return -1;
    }
}
