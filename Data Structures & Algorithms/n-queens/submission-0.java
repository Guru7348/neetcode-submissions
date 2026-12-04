class Solution {
    public List<List<String>> solveNQueens(int n) {
        String[][] board = new String[n][n];
        List<List<String>> result = new ArrayList<>();
        for(int i=0;i<n;i++){
            Arrays.fill(board[i],".");
        }
        backtrack(board,n,0,result);
        return result;
    }

    void backtrack(String[][] board,int n,int index,List<List<String>> result){
        if(index == n){
            List<String> current = new ArrayList<>();
            for (String[] row : board) {
                current.add(String.join("", row));
            }
            result.add(current);
            return;
        }
        for(int j=0;j<n;j++){
            if(queenSafe(index,j,board,n)){
                board[index][j] = "Q";
                backtrack(board,n,index+1,result);
                board[index][j] = ".";
            }

        }
    }

    boolean queenSafe(int i,int j,String[][] board,int n){
        int row = i;
        int column = j;
        while(row>=0 && column<n){
            if(board[row][column] == "Q"){
                return false;
            }
            row--;
            column++;
        }
        row = i;
        column = j;
        while(row>=0){
            if(board[row][column] == "Q"){
                return false;
            }
            row--;
        }
        row = i;
        column = j;
        while(row>=0 && column>=0){
            if(board[row][column] == "Q"){
                return false;
            }
            row--;
            column--;
        }
        return true;
    }
}
