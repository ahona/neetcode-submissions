class Solution {
    public int numIslands(char[][] grid) {

        int rows = grid.length;
        int cols = grid[0].length;
        int count = 0;

        boolean visited[][] = new boolean[rows][cols];
        
        for(int i = 0; i< rows; i++){
            for(int j=0; j<cols; j++){

                if(grid[i][j] == '1' && !visited[i][j]){
                    dfsRec(grid, visited, i, j);
                    count++;
                }
            }
        }
        return count;
    }

        public void dfsRec(char[][] grid,  boolean visited[][], int r, int c){

            if(r<0 || c<0 || r >= grid.length || c >= grid[0].length) return;

            if(visited[r][c] || grid[r][c] == '0') return;

            visited[r][c] = true;

            dfsRec(grid, visited, r, c-1);
            dfsRec(grid, visited, r, c+1);
            dfsRec(grid, visited, r+1, c);
            dfsRec(grid, visited, r-1, c);
        }
        
    
}