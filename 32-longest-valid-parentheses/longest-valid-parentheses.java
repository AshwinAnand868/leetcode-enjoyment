class Solution {
    public int longestValidParentheses(String s) {
        Stack<Integer> stack = new Stack<>();
        int result = 0;

        // to maintain the length
        stack.push(-1);

        for(int i = 0; i < s.length(); ++i) {
            char curr = s.charAt(i);

            if(curr == '(') {
                // add the position for the opening bracket
                stack.push(i);
            } else {
                // remove the topmost bracket to keep track of length
                stack.pop();
                if(stack.isEmpty()) {
                    stack.push(i);
                } else {
                    result = Math.max(result, i - stack.peek());
                }
            }
        }

        return result;
    }
}