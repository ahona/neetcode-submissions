class Solution {
    public int orangesRotting(int[][] grid) {

       int rowLen = grid.length;
        int colLen = grid[0].length;
        boolean[][] isRotten = new boolean[rowLen][colLen];
        int freshCount = 0;
        Queue<RotO> queue = new LinkedList<>();

        for (int i = 0; i < rowLen; i++) {
            for (int j = 0; j < colLen; j++) {

                if (grid[i][j] == 2) {
                    queue.offer(new RotO(i, j, 0));
                }

                if (grid[i][j] == 1) {
                    freshCount++;
                }

            }
        }

        int maxTime = 0;
        int processCount = 0;

        while (!queue.isEmpty()) {
            RotO curr = queue.poll();
            int currRow = curr.r;
            int currCol = curr.c;
            int currTime = curr.time;

            maxTime = Math.max(maxTime, currTime);

            int[] delRow = {-1, 0, 1, 0};
            int[] delCol = {0, -1, 0, 1};


                for (int i = 0; i < 4; i++) {
                    int nRow = currRow + delRow[i];
                    int nCol = currCol + delCol[i];
                    RotO newRot = new RotO(nRow, nCol, currTime + 1);
                    if (nRow >= 0 && nRow < grid.length && nCol >= 0 && nCol < grid[0].length && !isRotten[nRow][nCol] && grid[nRow][nCol] == 1) {
                        queue.offer(newRot);
                        isRotten[nRow][nCol] = true;
                        processCount++;
                    }
            }

        }

        return (processCount == freshCount) ? maxTime : -1;

    }



}

class RotO{

    int r;
    int c;
    int time;

    public RotO(int r, int c, int time){
        this.r=r;
        this.c=c;
        this.time=time;
    }
}
