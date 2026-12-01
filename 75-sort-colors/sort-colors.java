class Solution {
    public void sortColors(int[] nums) {
        int n = nums.length;
        int current = 0;
        int left = 0;
        int right = n - 1;

        while(current <= right) {
            if(nums[current] == 0) {
                // replace left with current and increment current, left
                int temp = nums[left];
                nums[left] = nums[current];
                nums[current] = temp;

                current++;
                left++;
            } else if(nums[current] == 1) {
                current++;
            } else {
                int temp = nums[right];
                nums[right] = nums[current];
                nums[current] = temp;

                right--;
            }
        }
    }
}