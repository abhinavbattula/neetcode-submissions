class Solution {
    TrieNode root;
    
    public List<String> findWords(char[][] board, String[] words) {
        Set<String> res = new HashSet<>();
        
        // Build Trie
        for(String word : words) {
            addWord(word);
        }
        
        // Search from every cell
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                dfs(board, root, r, c, res, new StringBuilder());
            }
        }
        
        return new ArrayList<>(res);
    }

    private void dfs(char[][] board, TrieNode node, int row, int col, 
                     Set<String> res, StringBuilder word) {
        
        // Boundary checks
        if(row < 0 || col < 0 || row >= board.length || col >= board[0].length || 
           board[row][col] == '*') {
            return;
        }
        
        char temp = board[row][col];
        
        // Check if character exists in Trie
        if(node.children.get(temp) == null) {
            return;
        }
        
        // Move to child node
        TrieNode curr = node.children.get(temp);
        
        // Mark visited and build word
        board[row][col] = '*';
        word.append(temp);
        
        // Check if current path forms a word
        if(curr.isWord) {
            res.add(word.toString());
        }
        
        // Continue DFS in 4 directions
        dfs(board, curr, row+1, col, res, word);
        dfs(board, curr, row-1, col, res, word);
        dfs(board, curr, row, col+1, res, word);
        dfs(board, curr, row, col-1, res, word);
        
        // Backtrack
        word.deleteCharAt(word.length() - 1);
        board[row][col] = temp;
    }

    private void addWord(String word) {
        if(root == null) {
            root = new TrieNode(false, new HashMap<>());
        }
        
        TrieNode curr = root;
        for(char c : word.toCharArray()) {
            if(curr.children.get(c) == null) {
                curr.children.put(c, new TrieNode(false, new HashMap<>()));
            }
            curr = curr.children.get(c);
        }
        curr.isWord = true;
    }
}

class TrieNode{
    boolean isWord;
    Map<Character, TrieNode> children;
    
    public TrieNode(boolean isWord, Map<Character, TrieNode> children){
        this.isWord = isWord;
        this.children = children;
    }
}  
