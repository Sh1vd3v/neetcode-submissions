class Solution {
    public boolean exist(char[][] board, String word) {

        for(int i = 0 ; i < board.length; i++){
            for(int j = 0 ; j < board[0].length; j++){
                if(board[i][j] == word.charAt(0)){
                    if(helper(board, i , j, word, 0))
                        return true;
                }
            }
        }
        return false;
        
    }

    private boolean helper(char[][] b, int i , int j , String word, int ind){
        if (ind >= word.length()) return true;

        if(i < 0 || i >= b.length || j < 0 || j >= b[0].length)
            return false;

        if(b[i][j] != word.charAt(ind))   return false;
        char temp = b[i][j];

        b[i][j] = ' ';

        boolean ans =  helper(b, i + 1, j, word, ind+1) || 
                helper(b, i , j + 1, word, ind+1) || 
                helper(b, i - 1, j, word, ind+1) || 
                helper(b, i , j-1, word, ind+1) ;

        b[i][j] = temp;

        return ans;
                
    }
}
