class Solution {
    public boolean isValidSudoku(char[][] board) {

        //rows
        for(int r=0; r<9;r++){
            Set<Character> set = new HashSet<>();
            for(int c=0; c<9;c++){
                if(set.contains(board[r][c]) && board[r][c] != '.'){
                    return false;
                }else{
                    set.add(board[r][c]);
                }
            }
        }

        //cols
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
        for(int boxR =0; boxR<9; boxR+=3){
            for(int boxC=0; boxC<9; boxC+=3){
                Set<Character> set = new HashSet<>();

                for(int r=boxR; r<boxR+3; r++){
                    for(int c=boxC; c<boxC+3; c++){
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
