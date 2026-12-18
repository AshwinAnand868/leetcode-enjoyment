class Solution {
    public String reverseWords(String s) {
        s = s.trim();

        String[] words = s.split("\\s+");
        // Stack<String> stack = new Stack<>();

        // for(int i = 0; i < words.length; ++i) {
        //     stack.push(words[i]);
        // }

        StringBuilder sb = new StringBuilder();
        int n = words.length;

        for(int i = n - 1; i >= 0; --i) {
            sb.append(words[i]);
            sb.append(" ");
        }

        // while(!stack.isEmpty()) {
        //     sb.append(stack.pop());
        //     sb.append(" ");
        // }

        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }
}