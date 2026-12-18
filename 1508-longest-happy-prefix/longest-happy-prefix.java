class Solution {
    public int[] computeLPS(String s) {
        int m = s.length();
        int[] lps = new int[m];

        int i = 1, len = 0;

        while(i < m) {
            if(s.charAt(i) == s.charAt(len)) {
                len++;
                lps[i] = len;
                ++i;
            } else {
                if(len == 0) {
                    lps[i] = len;
                    ++i;
                } else {
                    len = lps[len - 1];
                }
            }
        }

        return lps;
    }

    public String longestPrefix(String s) {
        int[] lps = computeLPS(s);
        return s.substring(0, lps[lps.length - 1]);
    }
}