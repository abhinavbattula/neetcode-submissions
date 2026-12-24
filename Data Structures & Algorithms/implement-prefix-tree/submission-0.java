class PrefixTree {
    PrefixNode root;

    public PrefixTree() {
         this.root = new PrefixNode(false, new HashMap<>());
    }

    public void insert(String word) {
        PrefixNode curr = this.root;

        for(char c : word.toCharArray()){
            if(curr.children.get(c) == null){
                curr.children.put(c, new PrefixNode(false, new HashMap<>()));
            }
            curr= curr.children.get(c);
        }
        curr.word=true;
    }

    public boolean search(String word) {

        PrefixNode curr = this.root;

        for(char c: word.toCharArray()) {
            if(curr.children.get(c) == null) {
                return false;
            }
            curr= curr.children.get(c);
        }
        return curr.word;
    }

    public boolean startsWith(String prefix) {
        PrefixNode curr = this.root;
        for(char c : prefix.toCharArray()) {
            if(curr.children.get(c) == null){
                return false;
            }
            curr= curr.children.get(c);
        }
        return true;
    }
}

class PrefixNode {
    boolean word;
    Map<Character, PrefixNode> children;

    public PrefixNode(boolean word, Map<Character, PrefixNode> children) {
        this.word= word;
        this.children=children;
    }
}
