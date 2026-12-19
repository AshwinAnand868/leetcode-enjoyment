
class Solution {

    public int helper(int i, int j, int n, int m, String word1, String word2, int[][] dp) {

        if (i == n) {
            return m - j;
        }

        if (j == m) {
            return n - i;
        }

        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        if (word1.charAt(i) == word2.charAt(j)) {
            return dp[i][j] = helper(i + 1, j + 1, n, m, word1, word2, dp);
        }

        int insert = helper(i, j + 1, n, m, word1, word2, dp);
        int delete = helper(i + 1, j, n, m, word1, word2, dp);
        int replace = helper(i + 1, j + 1, n, m, word1, word2, dp);

        return dp[i][j] = 1 + Math.min(insert, Math.min(delete, replace));
    }

    public int minDistance(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();

        int[][] dp = new int[n][m];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return helper(0, 0, n, m, word1, word2, dp);
    }
}
