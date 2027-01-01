class TrieNode {
    TrieNode [] children = new TrieNode [26];
    boolean isEnd = false;
}

class Trie {
    TrieNode root ;

    public Trie(){
        root = new TrieNode();
    }

    public void addWord(String word){

        TrieNode curr = root;

        for(char ch : word.toCharArray()){
            if(curr.children[ch - 'a'] == null) curr.children[ch - 'a'] = new TrieNode();
            curr = curr.children[ch - 'a'];
        }

        curr.isEnd = true;
    }
}


class Solution {
    public List<String> findWords(char[][] board, String[] words) {

        Set<String> ans = new HashSet<>();

        Trie trie = new Trie();

        for(String word : words){
            trie.addWord(word);
        }
        TrieNode root = trie.root;

        for(int i = 0; i < board.length; i++){
            for(int j = 0 ; j < board[0].length; j++){
                
               if(root.children[board[i][j] - 'a'] != null){
                    helper(root, i, j, new StringBuilder(),board, ans);
               }
            }
        }
        return new ArrayList<>(ans);
        
    }

    private void helper(TrieNode root, int i, int j, StringBuilder str, char[][] mat, Set<String> ans){
        

        if(i < 0 || j < 0 || i >= mat.length || j >= mat[0].length || mat[i][j] == '.') return;

       // System.out.println(str.toString() + " " + mat[i][j] + " " + root.isEnd);

        char ch = mat[i][j];

        if(root.children[ch - 'a'] == null) return; 

        str.append(ch);


        if(root.children[ch - 'a'].isEnd) {
            //System.out.println("adding" + str.toString());
            ans.add(str.toString());
        }


        mat[i][j] = '.';

        helper(root.children[ch - 'a'], i+1, j, str, mat, ans);
        helper(root.children[ch - 'a'], i-1, j, str, mat, ans);
        helper(root.children[ch - 'a'], i, j + 1, str, mat, ans);
        helper(root.children[ch - 'a'], i, j - 1, str, mat, ans);

        mat[i][j] = ch;
        str.deleteCharAt(str.length() - 1);
        
        
    }
}
