class Solution {
    public List<String> generateParenthesis(int n) {
        StringBuilder current = new StringBuilder("");
        List<String> result = new ArrayList<>();
        backtrack(current,n,0,0,result);
        return result;
    }

    private void backtrack(StringBuilder current,int n,int left,int right,List<String> result){
        if(current.length()==n*2){
            result.add(current.toString());
            return;
        }
        if(left < n){
            current.append("(");
            backtrack(current,n,left+1,right,result);
            current.deleteCharAt(current.length()-1);
        }
        if(right<left){
            current.append(")");
            backtrack(current,n,left,right+1,result);
            current.deleteCharAt(current.length()-1);
        }
    }
}
