class Pair{

    private int i,j;
    public Pair(int i,int j){
        this.i = i;
        this.j = j;
    }

    @Override
    public boolean equals(Object obj){
        if(!(obj instanceof Pair)) return false;
        Pair pair = (Pair) obj;
        return this.i == pair.i && this.j == pair.j;
    }

    @Override
    public int hashCode(){
        return Objects.hash(i,j);
    }
}

class Solution {
    public boolean exist(char[][] board, String word) {
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[i].length;j++){
                if(board[i][j] == word.charAt(0) && backtrack(new HashMap<>(),word,0,i,j,board)){
                    return true;
                }
            }
        }
        return false;
    }

    private Boolean backtrack(Map<Pair,Boolean> visited,String word,int index,int i,int j,char[][] board){
        if(index==word.length()-1){
            return true;
        }
        visited.put(new Pair(i,j),true);
        if(i+1<board.length && !visited.containsKey(new Pair(i+1,j)) && board[i+1][j] == word.charAt(index+1)){
            if(backtrack(visited,word,index+1,i+1,j,board)) return true;
        }
        if(j+1<board[i].length && !visited.containsKey(new Pair(i,j+1)) && board[i][j+1] == word.charAt(index+1)){
            if(backtrack(visited,word,index+1,i,j+1,board)) return true;
        }
        if(j-1>=0 && !visited.containsKey(new Pair(i,j-1)) && board[i][j-1] == word.charAt(index+1)){
            if(backtrack(visited,word,index+1,i,j-1,board)) return true;
        }
        if(i-1>=0 && !visited.containsKey(new Pair(i-1,j)) && board[i-1][j] == word.charAt(index+1)){
            if(backtrack(visited,word,index+1,i-1,j,board)) return true;
        }
        visited.remove(new Pair(i,j));

        return false;

    }
}
