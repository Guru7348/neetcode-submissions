class Solution {
    public int findMin(int[] nums) {
        return binarySearch(0,nums.length-1,nums);
    }

    public int binarySearch(int low,int high,int[] nums){
        if(low==high) return nums[low];

        int mid = low + (high-low)/2;
        if(nums[mid]>nums[high]) return binarySearch(mid+1,high,nums);
        return binarySearch(low,mid,nums); 
    }
}
