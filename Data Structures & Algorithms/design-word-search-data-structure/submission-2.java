class TrieNode {
    TrieNode [] children = new TrieNode[26];
    boolean isEnd = false;
}

class WordDictionary {

    TrieNode root;

    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode curr = root;

        for(char ch : word.toCharArray()){
            if(curr.children[ch - 'a'] == null) curr.children[ch - 'a'] = new TrieNode();
            curr = curr.children[ch - 'a'];
        }

        curr.isEnd = true;
    }

    public boolean search(String word) {
        TrieNode curr = root;

        return helper(root, word, 0);

    }

    public boolean helper(TrieNode root, String word, int ind){
        
        if(ind == word.length()) return root.isEnd;
        

        if(word.charAt(ind) == '.')
        {
            for(int i = 0; i < 26 ; i++){
                if(root.children[i] != null){
                    if(helper(root.children[i], word, ind+1))
                        return true;
                }
            }
        }
        else{
            if(root.children[word.charAt(ind) - 'a'] == null) return false;
            else{ 
                if(helper(root.children[word.charAt(ind) - 'a'], word, ind + 1))
                    return true;
        }
        }
        return false;

    }
}
