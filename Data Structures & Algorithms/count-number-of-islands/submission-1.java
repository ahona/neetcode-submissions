class Solution {
    public int numIslands(char[][] grid) {

        int rows = grid.length;
        int cols = grid[0].length;

        boolean[][] visited = new boolean[rows][cols];

        int count =0;
        for(int i=0; i<rows; i++){
            for (int j=0; j<cols; j++){
                if(grid[i][j] == '1' && !visited[i][j]){
                    checkIsland(grid, visited, i, j);
                    count++;
                }
            }
        }
        return count;
        
    }

    public void checkIsland(char[][] grid, boolean[][] visited , int r, int c){

        if(r < 0 || c < 0 | r >= grid.length || c >= grid[0].length) return;

        if(grid[r][c] == '0' || visited[r][c]) return;

        visited[r][c] = true;

        checkIsland(grid, visited, r+1, c);
        checkIsland(grid, visited, r-1, c);
        checkIsland(grid, visited, r, c+1);
        checkIsland(grid, visited, r, c-1);
    }

}
