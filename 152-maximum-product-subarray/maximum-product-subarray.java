class Solution {
    public int maxProduct(int[] nums) {
        int minSoFar = nums[0];
        int maxSoFar = nums[0];

        // Multiplying two negative numbers can produce a maximum positive result
        int result = nums[0];

        for (int i = 1; i < nums.length; ++i) {
            int curr = nums[i];

            // If current is negative, swap max and min
            if (curr < 0) {
                int temp = maxSoFar;
                maxSoFar = minSoFar;
                minSoFar = temp;
            }

            // Either start a new subarray or extend the existing one
            maxSoFar = Math.max(curr, maxSoFar * curr);
            minSoFar = Math.min(curr, minSoFar * curr);

            result = Math.max(result, maxSoFar);
        }

        return result;
    }
}