class WordDictionary {

    private class Node{
        boolean isEnd = false;
        Node[] children = new Node[26];
    }

    private Node root;
    public WordDictionary() {
        root = new Node();
    }

    public void addWord(String word) {
        Node curr = root;

        for(char ch : word.toCharArray()){
            int ind = ch - 'a';

            if(curr.children[ind] == null)  curr.children[ind] = new Node();

            curr = curr.children[ind];
        }

        curr.isEnd = true;
    }

    public boolean search(String word) {

        return dfs(word, 0 , root);

    }

    private boolean dfs(String word, int pos, Node curr){

        if(curr == null) return false;
        if(pos == word.length()) return curr.isEnd;


        char ch = word.charAt(pos);

        if(ch == '.'){
            for(int i = 0; i < 26; i++){
                if(dfs(word, pos+1, curr.children[i]) == true)
                    return true;
            }
        }
        else{
            int ind = ch - 'a';
            if(dfs(word, pos+ 1 , curr.children[ind]) == true)  return true;
        }

        return false;

    }
}
