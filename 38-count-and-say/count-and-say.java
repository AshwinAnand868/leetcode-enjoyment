class Solution {

    // first of all we have to find the RLE of the current string, that we will do using our
    // rle function

    public String rle(String s) {
        int count = 1;
        int n = s.length();

        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < n - 1; ++i) {
            if(s.charAt(i) == s.charAt(i + 1)) {
                count++;
            } else {
                sb.append(count);
                sb.append(s.charAt(i));
                // we reset the count then
                count = 1;
            }
        }

        if(count > 0) {
            sb.append(count);
            sb.append(s.charAt(s.length() - 1));
        }

        return sb.toString();
    }

    // recursive helper
    public String countAndSayRecursive(int currNum, int upto, String curr) {
        if(currNum == upto) {
            return curr;
        }

        // we first get the curr's rle
        curr = rle(curr);
        return countAndSayRecursive(currNum + 1, upto, curr);
    }

    public String countAndSay(int n) {
        if(n == 1) {
            return "1";
        }

        return countAndSayRecursive(1, n, "1");
    }
}