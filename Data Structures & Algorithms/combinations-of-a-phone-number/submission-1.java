class Solution {

    Map<Integer,List<String>> map = new HashMap<>();
    public List<String> letterCombinations(String digits) {
        loadMap();
        List<String> result = new ArrayList<>();
        if(digits.isEmpty()) return result;
        backtrack(0,digits,result,new StringBuilder(""));
        return result;
    }

    void backtrack(int index,String digits,List<String> result,StringBuilder s){
        if(index == digits.length()){
            result.add(s.toString());
            return;
        }
        for(String st : map.get(digits.charAt(index) - '0')){
            s.append(st);
            backtrack(index+1,digits,result,s);
            s.deleteCharAt(s.length()-1);
        }

    }

    void loadMap(){
        map.put(2,Arrays.asList("a","b","c"));
        map.put(3,Arrays.asList("d","e","f"));
        map.put(4,Arrays.asList("g","h","i"));
        map.put(5,Arrays.asList("j","k","l"));
        map.put(6,Arrays.asList("m","n","o"));
        map.put(7,Arrays.asList("p","q","r","s"));
        map.put(8,Arrays.asList("t","u","v"));
        map.put(9,Arrays.asList("w","x","y","z"));
    }
}
