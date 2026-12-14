class Solution {

    int[][] directions = {
        {-1,0},
        {+1,0},
        {0,-1},
        {0,+1}
    };
    public void solve(char[][] board) {
        int rows = board.length;
        int columns = board[0].length;
        boolean[][] connected  = new boolean[rows][columns];
        boolean[][] visited = new boolean[rows][columns];
        for(int i=0;i<rows;i++){
            dfs(i,0,connected,board,visited);
            dfs(i,columns-1,connected,board,visited);
        }
        for(int j=0;j<columns;j++){
            dfs(0,j,connected,board,visited);
            dfs(rows-1,j,connected,board,visited);
        }
        for(int i = 1; i<rows-1;i++){
            for(int j=1;j<columns-1;j++){
                if(board[i][j] == 'O' && !connected[i][j] ){
                    board[i][j] = 'X';
                }
            }
        }
    }

    void dfs(int row,int column,boolean[][] connected,char[][] board,boolean[][] visited){
        if(visited[row][column] || board[row][column] == 'X') return;
        visited[row][column] = true;
        connected[row][column] = true;
        for(int i=0;i<directions.length;i++){
            int nr = row + directions[i][0];
            int nc = column + directions[i][1];
            if(nr>=0 && nr<board.length && nc>= 0 && nc < board[0].length && board[nr][nc] == 'O'){
                dfs(nr,nc,connected,board,visited);
            }
        }
    }
}
