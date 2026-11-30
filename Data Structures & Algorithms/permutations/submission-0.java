class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        int size = nums.length;
        boolean[] visited = new boolean[size];
        recurse(size,new ArrayList<>(),result,visited,nums);
        return result;
        
    }

    private void recurse(int size,List<Integer> list,List<List<Integer>> result,boolean[] visited,int[] nums){
        if(list.size() == size){
            result.add(new ArrayList<>(list));
        }
        for(int i=0;i<size;i++){
            if(visited[i]) continue;
            visited[i] = true;
            list.add(nums[i]);
            recurse(size,list,result,visited,nums);
            list.removeLast();
            visited[i] = false;
        }
    }
}
