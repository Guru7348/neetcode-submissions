class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        StringBuilder current = new StringBuilder("");
        backtrack(result,s,0,new ArrayList<>());
        return result;
    }

    void backtrack(List<List<String>> result,String s,int index,List<String> curList){
        if(index == s.length()){
            result.add(new ArrayList<>(curList));
        }
        for(int i =index;i<s.length();i++){
            String subString = s.substring(index,i+1);
            if(checkPalindrome(subString)){
                curList.add(subString);
                backtrack(result,s,i+1,curList);
                curList.removeLast();
            }
        }
    }

    boolean checkPalindrome(String s){
        int l = 0;
        int r = s.length()-1;
        while(l<r){
            if(s.charAt(l)!=s.charAt(r)) return false;
            l++;r--;
        }
        return true;
    }
}
