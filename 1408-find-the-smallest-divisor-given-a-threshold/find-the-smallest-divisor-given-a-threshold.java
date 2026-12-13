class Solution {

    // why this is bsoa because here in this question we have been asked to find a divisor
    // from soemwhere like the range is not fixed yet and also we have to try the numbers
    // one by one starting from a range to a max value and after a certain range value that
    // result goes valid to invalid - and this behavior pattern is done through bsoa

    // there will be a function that finds maximum range element
    // finds the max element
    private int getMax(int[] nums) {
        int maxI = -1;
        int max = -1;
        for(int i = 0; i < nums.length; ++i) {
            if(nums[i] > max) {
                max = nums[i];
                maxI = i;
            }
        }

        return max;
    }

    // helper for binary search on answer always
    // in this question we find the total sum to apply in the binary search condition
    private boolean isDivisorGood(int[] nums, int divisor, int threshold) {
        int result = 0;

        for(int i = 0; i < nums.length; ++i) {
            if(nums[i] % divisor == 0) {
                result += nums[i] / divisor;
            } else {
                result += nums[i] / divisor;
                result += 1;
            }
        }

        return result <= threshold;
    }

    public int smallestDivisor(int[] nums, int threshold) {
        int low = 1;
        int high = getMax(nums);

        int ans = -1;

        while(low <= high) {
            int mid = low + (high - low) / 2;

            if(isDivisorGood(nums, mid, threshold)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ans;
    }
}