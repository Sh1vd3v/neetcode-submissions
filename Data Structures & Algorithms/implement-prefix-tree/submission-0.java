class PrefixTree {

    private class Node{
        boolean isEnd = false;
        Node [] children = new Node[26];
    }

    private Node root = null;

    public PrefixTree() {
        root = new Node();
    }

    public void insert(String word) {
        Node curr = root;

        for(char ch : word.toCharArray()){
            int ind = ch - 'a';
            if(curr.children[ind] == null){
                curr.children[ind] = new Node();
            }
            curr = curr.children[ind];
        }

        curr.isEnd = true;
    }

    public boolean search(String word) {

        Node curr = root;

        for(char ch : word.toCharArray()){
            int ind = ch - 'a';

            if(curr.children[ind] == null) return false;

            curr = curr.children[ind];
        }

        return curr.isEnd;


    }

    public boolean startsWith(String prefix) {
        Node curr = root;

        for(char ch : prefix.toCharArray()){
            int ind = ch - 'a';

            if(curr.children[ind] == null) return false;

            curr = curr.children[ind];
        }

        return true;
    }
}
