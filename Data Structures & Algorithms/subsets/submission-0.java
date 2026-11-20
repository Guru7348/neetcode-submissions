class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        recursion(nums,0,result,nums.length,new ArrayList<>());
        return result;

    }

    void recursion(int[] nums,int i,List<List<Integer>> result,int n,List<Integer> selected){
        if(i == n){
            result.add(new ArrayList<>(selected));
            return;
        }
        selected.add(nums[i]);
        recursion(nums,i+1,result,n,selected);
        selected.remove(Integer.valueOf(nums[i]));
        recursion(nums,i+1,result,n,selected);
        return;
    }
}
