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
    HashMap<Node,Node> temp;
    public Node cloneGraph(Node node) {
        temp=new HashMap<>();
        return clone(node);
    }
    private Node clone(Node node){
        if(node==null){return null;}
        if(temp.containsKey(node)){return temp.get(node);}
        Node r = new Node(node.val);
        temp.put(node,r);
        for(Node n : node.neighbors){
            r.neighbors.add(clone(n));
        }
        return r;
    }
}