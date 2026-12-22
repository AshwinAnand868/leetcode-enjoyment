class Solution {

    List<String> addresses = new ArrayList<>();

    private boolean isValid(String str) {
        if(str.length() > 1 && str.charAt(0) == '0') {
            return false;
        }

        int num = Integer.parseInt(str);
        return num <= 255;
    }

    private void backtrack(int index, String temp, String s, int part) {

        if(part == 4) {
            if(index == s.length()) {
                addresses.add(temp);
            }
            return;
        }

        for(int len = 1; len <= 3; ++len) {

            if(index + len > s.length()) break;

            String segment = s.substring(index, index + len);

            if(!isValid(segment)) continue;

            String newTemp = temp.isEmpty()
                    ? segment
                    : temp + "." + segment;

            backtrack(index + len, newTemp, s, part + 1);
        }
    }

    public List<String> restoreIpAddresses(String s) {
        backtrack(0, "", s, 0);
        return addresses;
    }
}