class Solution {
    public String longestCommonPrefix(String[] strs) {
        if(strs == null && strs.length == 0) {
            return "";
        }

        int n = strs[0].length();

        for(int i = 0; i < n; ++i) {
            for(int j = 1; j < strs.length; ++j) {

                // if the current ongoing string length is equal to i
                // or the character at j string is not equal to character
                // at ith string
                if(i == strs[j].length() || strs[j].charAt(i) != strs[0].charAt(i)) {
                    return strs[0].substring(0, i);
                }
            }
        }

        return strs[0];

        
    }
}