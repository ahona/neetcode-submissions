class Solution {
    public int orangesRotting(int[][] grid) {

        int rows = grid.length;
        int cols = grid[0].length;
        boolean[][] rotten = new boolean[rows][cols];
        Queue<RotO> queue = new LinkedList<>();
        int countFresh =0;

        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                if(grid[i][j] == 2){
                    queue.add(new RotO(i, j, 0));
                    rotten[i][j] = true;
                }

                if(grid[i][j] == 1) countFresh++;
            }
        }

        return checkOrangesRotten(grid, rotten, queue, countFresh);  

    }

    public int checkOrangesRotten(int[][] grid, boolean[][] rotten, Queue<RotO> queue, int countFresh){

        int[] mRow  = {0, -1, 0, 1};
        int[] mCol = {1, 0, -1, 0};
        int maxTime = 0;
        int count =0;

        while(!queue.isEmpty()){
            RotO curr = queue.poll();
            int r = curr.cRow;
            int c = curr.cCol;
            int t = curr.time;
            maxTime = Math.max(maxTime, t);

          for(int i=0; i<4; i++){
            int newRow = r+mRow[i];
            int newCol = c+mCol[i];
            if(newRow>=0 && newRow<grid.length && newCol>=0 && newCol < grid[0].length  && grid[newRow][newCol] ==1 && !rotten[newRow][newCol]){
                queue.add(new RotO(newRow, newCol, t+1));
                rotten[newRow][newCol] = true;
                count++;
            }

          }

        }

        return (count == countFresh)? maxTime : -1;
    }

}

class RotO{
    int cRow;
    int cCol;
    int time;

    public RotO(int cRow, int cCol, int time){
        this.cRow= cRow;
        this.cCol= cCol;
        this.time = time;
    }
}
