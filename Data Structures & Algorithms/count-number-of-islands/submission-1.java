class Solution {
    public int numIslands(char[][] grid) {
        int islands = 0;
        int rows = grid.length;
        int columns = grid[0].length;
        boolean[][] visited = new boolean[rows][columns];
        for(boolean[] row : visited){
            Arrays.fill(row,false);
        }
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                if(grid[i][j]=='1' && !visited[i][j]){
                    islands++;
                    backtrack(visited,i,j,grid);
                }
            }
        }
        return islands;

    }

    void backtrack(boolean[][] visited,int i,int j,char[][] grid){
        visited[i][j] = true;
        if(i+1 < grid.length && !visited[i+1][j] && grid[i+1][j] == '1'){
            backtrack(visited,i+1,j,grid);
        }
        if(i-1 >= 0 && !visited[i-1][j] && grid[i-1][j] == '1'){
            backtrack(visited,i-1,j,grid);
        }
        if(j+1 < grid[0].length && !visited[i][j+1] && grid[i][j+1] == '1'){
            backtrack(visited,i,j+1,grid);
        }
        if(j-1 >= 0 && !visited[i][j-1] && grid[i][j-1] == '1'){
            backtrack(visited,i,j-1,grid);
        }
    }
}
