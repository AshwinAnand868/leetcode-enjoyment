class Solution {

    private void backtrack(int index, String s, int n,
            List<List<String>> partition, List<String> temp) {

        if (index == s.length()) {
            partition.add(new ArrayList<>(temp));
            return;
        }

        for (int i = index; i < n; ++i) {
            if (isPalindrome(index, i, s)) {
                temp.add(s.substring(index, i + 1));
                backtrack(i + 1, s, n, partition, temp);
                temp.remove(temp.size() - 1);
            }
        }
    }

    private boolean isPalindrome(int start, int end, String s) {
        while (start <= end) {
            if (s.charAt(start) != s.charAt(end)) {
                return false;
            }

            start++;
            end--;
        }

        return true;
    }

    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();

        backtrack(0, s, s.length(), result, new ArrayList<>());

        return result;
    }
}