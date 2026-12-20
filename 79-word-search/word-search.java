class Solution {

    private boolean dfs(char[][] board, boolean[][] visited, String word, int i,
        int r, int c, int m, int n) {
        
        if(r >= m || r < 0 || c >= n || c < 0 || word.charAt(i) != board[r][c] || visited[r][c]) {
            return false;
        }


        if(i == word.length() - 1) {
            return true;
        }

        visited[r][c] = true;

        boolean result = dfs(board, visited, word, i + 1, r + 1, c, m, n) ||
                        dfs(board, visited, word, i + 1, r, c + 1, m, n) ||
                        dfs(board, visited, word, i + 1, r - 1, c, m, n) ||
                        dfs(board, visited, word, i + 1, r, c - 1, m, n);

        visited[r][c] = false;

        return result;
    }

    public boolean exist(char[][] board, String word) {

        int m = board.length;
        int n = board[0].length;

        boolean[][] visited = new boolean[m][n];

        for(int i = 0; i < m; ++i) {
            for(int j = 0; j < n; ++j) {
                if(dfs(board, visited, word,0, i, j, m, n)) {
                    return true;
                }
            }
        }

        return false;
    }


}