class Solution {
    public void islandsAndTreasure(int[][] grid) {

        int n = grid.length;
        int m = grid[0].length;
        boolean[][] visited = new boolean[n][m];
        Queue<StepO> queue = new LinkedList<>();

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(grid[i][j] == 0){
                    queue.add(new StepO(i, j, 0));
                }
            }
        }

        while(!queue.isEmpty()){
           StepO curr = queue.poll();
           int row = curr.r;
           int col = curr.c;
           int steps = curr.steps;

           int[] dRow = { -1, 0, 1, 0};
           int[] dCol = {0, -1, 0, 1};

        for (int i=0; i<4; i++){
            int nRow = dRow[i]+row;
            int nCol = dCol[i]+col;

            if(nRow<0 || nRow >=n || nCol<0 || nCol>=m || visited[nRow][nCol] || grid[nRow][nCol]<=0){
                continue;
            }
            queue.add(new StepO(nRow, nCol, steps+1));
            grid[nRow][nCol] = steps+1;
            visited[nRow][nCol] = true; 

        }

        }
        
    }
}

class StepO{
    int r;
    int c;
    int steps;

    public StepO(int r, int c, int steps){
        this.r=r;
        this.c=c;
        this.steps=steps;
        
    }
}
