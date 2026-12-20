
class Solution {

    String[] lettersMap = {
        "", "", "abc", "def", "ghi", "jkl", "mno",
        "pqrs", "tuv", "wxyz"
    };

    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();

        if(digits == null || digits.length() == 0) return result;

        backtrack(0, new StringBuilder(), result, digits);

        return result;
    }

    private void backtrack(int index, StringBuilder curr, List<String> result, String digits) {

        if(index == digits.length()) {
            result.add(curr.toString());
            return;
        }

        String currDigitLetters = lettersMap[digits.charAt(index) - '0'];

        for(char c : currDigitLetters.toCharArray()) {
            curr.append(c);
            backtrack(index + 1, curr, result, digits);
            curr.deleteCharAt(curr.length() - 1);
        }
    }
}
