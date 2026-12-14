class Solution {
    public void islandsAndTreasure(int[][] grid) {

        Queue<int[]> queue = new LinkedList<>();
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==0){
                    queue.offer(new int[]{i,j,0});
                }
            }
        }
        
        while(!queue.isEmpty()){
            int[] arr = queue.poll();
            int r = arr[0];
            int c = arr[1];
            int level = arr[2];

            if(r-1>=0 && grid[r-1][c] == Integer.MAX_VALUE ){
                grid[r-1][c] = level+1;
                queue.offer(new int[]{r-1,c,level+1});
            }
            if(r+1<grid.length && (grid[r+1][c] == Integer.MAX_VALUE)){
                grid[r+1][c] = level+1;
                queue.offer(new int[]{r+1,c,level+1});
            }
            if(c-1>=0 && (grid[r][c-1] == Integer.MAX_VALUE)){
                grid[r][c-1] = level+1;
                queue.offer(new int[]{r,c-1,level+1});
            }
            if(c+1<grid[0].length && (grid[r][c+1] == Integer.MAX_VALUE)){
                grid[r][c+1] = level+1;
                queue.offer(new int[]{r,c+1,level+1});
            }
        }
    }

}
