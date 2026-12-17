class Solution {
    public boolean isValidSudoku(char[][] board) {
        
     if(board ==null || board.length ==0) return false;

    //rows
     for(int i=0; i<9;i++){
        Set<Character> set = new HashSet<>();
        for(int j=0; j<9; j++){
            if(set.contains(board[i][j]) && board[i][j]!='.'){
                return false;
            }else{
                set.add(board[i][j]);
            }
        }
     }

     //cols
     for(int i=0; i<9; i++){
        Set<Character> set = new HashSet<>();
        for(int j=0; j<9; j++){
            if(set.contains(board[j][i]) && board[j][i]!='.'){
                return false;
            }else{
                set.add(board[j][i]);
            }
        }
     }

     //boxes
    int rLen = board.length;
    int cLen = board[0].length;

    for(int boxR = 0; boxR<rLen; boxR+=3){
        for(int boxC=0; boxC<cLen; boxC+=3){
            Set<Character> set = new HashSet<>();
            for(int i=boxR; i<boxR+3; i++){
                for(int j=boxC; j<boxC+3; j++){
                    if(set.contains(board[i][j]) && board[i][j]!='.'){
                return false;
            }else{
                set.add(board[i][j]);
            }

            }
        }
        }
    }
  return true;
}
}
