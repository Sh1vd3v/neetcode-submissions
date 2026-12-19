class Solution {
    public boolean isValidSudoku(char[][] board) {

        HashSet<Integer> hs ;

        for(int i = 0 ; i < board.length ; i++){
            hs = new HashSet<>();
            for(int j = 0 ; j < board[0].length; j++){
                if(board[i][j] != '.')
                {
                    if(hs.contains(board[i][j] - '0')) return false;
                    else hs.add(board[i][j] - '0');
                }
            }
        }

        for(int i = 0 ; i < board.length ; i++){
            hs = new HashSet<>();
            for(int j = 0 ; j < board[0].length; j++){
                if(board[j][i] != '.')
                {
                    if(hs.contains(board[j][i] - '0')) return false;
                    else hs.add(board[j][i] - '0');
                }
            }
        }

        for(int s = 0 ; s < 9 ; s++){

            hs = new HashSet<>();

            for(int i = 0 ; i < 3 ; i++){
                for(int j = 0 ; j < 3 ; j++){
                    int row = (s / 3) * 3 + i;
                    int col = ( s % 3) *  3 + j;
                    //System.out.println(row + " "  + col);
                    if(board[row][col] == '.') continue;
                    if(hs.contains(board[row][col] - '0')) return false;
                    else hs.add(board[row][col] - '0');
                }
            }        


        }

        return true;
        
    }
}
