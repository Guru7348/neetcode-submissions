class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        recurse(result,0,new ArrayList<>(),target,0,nums);
        return result;
    }

    public void recurse(List<List<Integer>> result,int sum,List<Integer> list,int target,int index,int[] nums){
        if(sum==target){
            result.add(new ArrayList<>(list));
            return;
        }
        if(index>=nums.length) return ;
        if(sum+nums[index] <= target){
            list.add(nums[index]);
            recurse(result,sum+nums[index],list,target,index,nums);
            list.remove(Integer.valueOf(nums[index]));
        }
        recurse(result,sum,list,target,index+1,nums);
    }
}
