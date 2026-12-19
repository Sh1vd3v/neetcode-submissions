class Solution {
    public boolean isValidSudoku(char[][] board) {

        HashSet<Character> hs =null;

        //validate rows
        for(int i = 0 ; i < 9 ; i++){
            hs = new HashSet<>();
            for(int j = 0; j < 9 ; j++){
                if(board[i][j]=='.') continue;
                if(hs.contains(board[i][j])) return false;
                else hs.add(board[i][j]);
            }
        }

        System.out.println("passed rows");

        //validate columns
        for(int i = 0 ; i < 9 ; i++){
            hs = new HashSet<>();
            for(int j = 0; j < 9 ; j++){
                if(board[j][i]=='.') continue;
                if(hs.contains(board[j][i])) return false;
                else hs.add(board[j][i]);
            }
        }

        System.out.println("passed columns");

        //validate cells

        for(int i = 0 ; i < 9 ; i++){
            hs = new HashSet<>();
            for(int m = 0 ; m < 3 ; m++){
                for(int n = 0 ; n < 3 ; n++){
                    int row = (i/3) * 3 + m;
                    int col = (i%3) * 3 + n;
                    if(board[row][col]=='.') continue;
                    if(hs.contains(board[row][col])) return false;
                    else hs.add(board[row][col]);
                }
            }
        }

        return true;
        
    }
}
