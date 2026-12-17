class Solution {
    public boolean isValidSudoku(char[][] board) {
        

        //rows
        for(int r=0; r<9; r++){
            Set<Character> set = new HashSet<>();
            for(int c=0; c<9; c++){
                if(set.contains(board[r][c]) && board[r][c] != '.'){
                    return false;
                }else{
                    set.add(board[r][c]);
                }
            }
        }

        //columns
        for(int c=0; c<9; c++){
            Set<Character> set = new HashSet<>();
            for(int r=0; r<9; r++){
                if(set.contains(board[r][c]) && board[r][c] != '.'){
                    return false;
                }else{
                    set.add(board[r][c]);
                }
            }
        }

        //individual boxes
        for(int boxRow =0; boxRow <9; boxRow+=3){
            for(int boxCol=0; boxCol <9; boxCol+=3){
                Set<Character> set = new HashSet<>();

                for(int r=boxRow; r<boxRow+3; r++){
                    for(int c=boxCol; c<boxCol+3; c++){
                        if(set.contains(board[r][c]) && board[r][c] != '.'){
                            return false;
                        }else{
                            set.add(board[r][c]);
                        }
                    }
                }
            }
        }
   return true;  
}
}
