/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {

        Map<Node , Node> map = new HashMap<>();
        Deque<Node> nodeList = new ArrayDeque<>();

        if(node == null) return node;
        map.put(node, new Node(node.val));

        nodeList.offer(node);

        while(!nodeList.isEmpty()){
            
            Node temp = nodeList.poll();
            Node curr = map.get(temp);

            for(Node n : temp.neighbors){

                if(!map.containsKey(n)){
                    map.put(n, new Node(n.val));
                    nodeList.offer(n);
                }
                curr.neighbors.add(map.get(n));
                
            }

        }

        return map.get(node);
        
    }
}