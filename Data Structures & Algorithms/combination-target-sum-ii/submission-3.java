class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates);
        recurse(result,0,0,target,candidates,new ArrayList<>());
        return new ArrayList<>(result);
    }

    public void recurse(List<List<Integer>> result,int sum,int index,int target,int[] candidates,List<Integer> list){

        if(sum==target){
            result.add(new ArrayList<>(list));
            return ;
        }
        if(index >= candidates.length) return ;
        for(int j=index;j<candidates.length;j++){
            if(j > index && candidates[j-1] == candidates[j]) continue;
            if(sum+candidates[j] <= target){
                list.add(candidates[j]);
                recurse(result,sum+candidates[j],j+1,target,candidates,list);
                list.removeLast();
            }
        }
    }

}
