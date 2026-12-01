class Solution {
    public void setZeroes(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;

        List<int[]> zeroesList = new ArrayList<>();

        for(int i = 0; i < m; ++i) {
            for(int j = 0; j < n; ++j) {
                if(matrix[i][j] == 0) {
                    zeroesList.add(new int[] {i, j});
                }
            }
        }

        Set<Integer> rowSet = new HashSet<>();
        Set<Integer> colSet = new HashSet<>();

        for(int i = 0; i < zeroesList.size(); ++i) {
            int row = zeroesList.get(i)[0];
            int col = zeroesList.get(i)[1];

            if(!rowSet.contains(row)) {
                rowSet.add(row);
                for(int j = 0; j < n; ++j) {
                    matrix[row][j] = 0;
                }
            }

            if(!colSet.contains(col)) {
                colSet.add(col);
                for(int j = 0; j < m; ++j) {
                    matrix[j][col] = 0;
                }
            }
        }
    }
}