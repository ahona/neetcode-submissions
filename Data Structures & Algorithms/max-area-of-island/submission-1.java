class Solution {

    int area = 0;
    public int maxAreaOfIsland(int[][] grid) {

        int rows = grid.length;
        int cols = grid[0].length;
        int max = 0;

        boolean[][] visited = new boolean[rows][cols];


        for(int i=0 ; i< rows; i++){
            for (int j=0; j<cols; j++){
                if(!visited[i][j] && grid[i][j] == 1){
                    area = 0;
                    checkIslandArea(grid, visited, i, j);
                    max = Math.max(area, max);
                }
            }
        }
        return max;  
    }
        public void checkIslandArea(int[][] grid, boolean[][] visited, int r, int c) {
            int rows = grid.length;
            int cols = grid[0].length;

            if(r < 0 || c <0 || r >= rows || c >= cols) return;
            if(grid[r][c] == 0 || visited[r][c]) return;

            visited[r][c] = true;
            area++;

            checkIslandArea(grid, visited, r+1, c);
            checkIslandArea(grid, visited, r-1, c);
            checkIslandArea(grid, visited, r, c+1);
            checkIslandArea(grid, visited, r, c-1);
        }
}
