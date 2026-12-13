class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {

         int rLen = heights.length;
        int cLen = heights[0].length;
        boolean[][] pacific = new boolean[rLen][cLen];
        boolean[][] atlantic = new boolean[rLen][cLen];

        int[] dRow = {-1, 0, 1, 0};
        int[] dCol = {0, 1, 0, -1};

        //pacific flow
        //left side
        for (int i = 0; i < rLen; i++) {
            if (!pacific[i][0]) {
                dfsRev(pacific, heights, i, 0, rLen, cLen, dRow, dCol);
            }
        }
        //upper
        for (int i = 0; i < cLen; i++) {
            if (!pacific[0][i]) {
                dfsRev(pacific, heights, 0, i, rLen, cLen, dRow, dCol);
            }
        }

        //atlantic flow
        //right side
        for (int i = 0; i < rLen; i++) {
            if (!atlantic[i][cLen - 1]) {
                dfsRev(atlantic, heights, i, cLen - 1, rLen, cLen, dRow, dCol);
            }
        }

        //lower end
        for (int i = 0; i < cLen; i++) {
            if (!atlantic[rLen - 1][i]) {
                dfsRev(atlantic, heights, rLen - 1, i, rLen, cLen, dRow, dCol);
            }
        }

        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i < rLen; i++) {
            for (int j = 0; j < cLen; j++) {
                if (pacific[i][j] && atlantic[i][j]) {
                    List<Integer> val = new ArrayList<>();
                    val.add(i);
                    val.add(j);
                    result.add(val);
                }
            }
        }

        return result;
    }

    private static void dfsRev(boolean[][] visited, int[][] heights, int r, int c, int rLen, int cLen, int[] dRow, int[] dCol) {
        visited[r][c] = true;

        for (int i = 0; i < dRow.length; i++) {
            int newR = r + dRow[i];
            int newC = c + dCol[i];

            if (newR >= 0 && newR < rLen && newC >= 0 && newC < cLen && heights[newR][newC] >= heights[r][c] && !visited[newR][newC]) {
                dfsRev(visited, heights, newR, newC, rLen, cLen, dRow, dCol);
            }
        }
    }
}
