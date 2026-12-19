class Solution {

    private class Trie{
        
        private Trie[] children = new Trie[26];
        String word;
        
        public void add(String word){
            Trie curr = this;
            
            for(char ch : word.toCharArray()){
                int ind= ch - 'a';

                if(curr.children[ind] == null){
                    curr.children[ind] = new Trie();
                }
                curr = curr.children[ind];
            }
            curr.word = word;
        }
    }


    public List<String> findWords(char[][] board, String[] words) {
        List<String> ans = new ArrayList<>();

        Trie trie = new Trie();

        for(String word : words){
            trie.add(word);
        }

        for(int i = 0 ; i < board.length; i++){
            for(int j = 0 ; j < board[0].length; j++){
                dfs(board, trie, i, j, ans);
            }
        }
        return ans;
    }

private void dfs(char[][] board, Trie trie, int i, int j,
                 List<String> ans) {

    if (i < 0 || j < 0 ||
        i >= board.length || j >= board[0].length ||
        board[i][j] == ' ' || trie.children[board[i][j] - 'a'] == null) {
        return;
    }

    char ch = board[i][j];

    // if (trie.children[ch - 'a'] == null) {
    //     return;
    // }

    trie = trie.children[ch - 'a'];

    if (trie.word != null) {
        ans.add(trie.word);
        trie.word = null; 
    }

    board[i][j] = ' ';

    dfs(board, trie, i + 1, j, ans);
    dfs(board, trie, i - 1, j, ans);
    dfs(board, trie, i, j + 1, ans);
    dfs(board, trie, i, j - 1, ans);

    board[i][j] = ch;
}

    
}
