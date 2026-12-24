class WordDictionary {
    
    TreeNode root;

    public WordDictionary() {
        this.root= new TreeNode(false, new HashMap<>());

    }

    public void addWord(String word) {
        TreeNode curr= this.root;
        for(char c: word.toCharArray()) {
            if(curr.children.get(c) == null){
                curr.children.put(c, new TreeNode(false, new HashMap()));
            }
            curr= curr.children.get(c);
        }
        curr.isWord=true;
    }

    public boolean search(String word) {
        TreeNode curr = this.root;
        return dfs(curr, word, 0);
    }

    private boolean dfs(TreeNode root,String word, int index){
        TreeNode curr = root;
        for(int i=index; i<word.length(); i++){
            if(word.charAt(i) == '.'){
                for(TreeNode child : curr.children.values()){
                    if(child!=null && dfs(child, word, i+1)){
                        return true;
                    }
                }
            return false;
            }
            else {
                if(curr.children.get(word.charAt(i))== null){
                    return false;
                    }
            curr= curr.children.get(word.charAt(i));
        }
        }
        return curr.isWord;
    }
}

class TreeNode {

    boolean isWord;
    Map<Character, TreeNode> children;

    public TreeNode( boolean isWord, Map<Character, TreeNode> children) {
        this.isWord = isWord;
        this.children = children;
    }
}
