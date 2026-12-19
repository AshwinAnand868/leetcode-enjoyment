class Solution {
    public String convert(String s, int numRows) {
        if(numRows == 1) {
            return s;
        }

        // we will need certain kinds of variables here

        // first of all we need is the direction of where the string is going   
        int dir = 0;

        List<Character>[] rows = new ArrayList[numRows];

        for(int i = 0; i < numRows; ++i) {
            rows[i] = new ArrayList<>();
        }

        int n = s.length();
        int rowIndex = 0;

        for(int i = 0; i < n; ++i) {
            char curr = s.charAt(i);

            // add the current character in the current index of the list
            rows[rowIndex].add(curr);

            if(rowIndex == 0) {
                dir = 1; // we reverse the directions
            } else if(rowIndex == numRows - 1) {
                dir = -1;
            }

            rowIndex += dir;
        }

        // by this time we have our rows containing the required characters

        // now we will build a string builder
        StringBuilder sb = new StringBuilder();

        for(List<Character> row : rows) {
            for(char c : row) {
                sb.append(c);
            }
        }

        return sb.toString();
    }
}