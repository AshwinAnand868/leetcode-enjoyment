class Solution {

    private long mergeAndCount(int[] nums, int left, int mid, int right) {
        int i = left;
        int j = mid + 1;
        long reverse = 0;

        int index = 0;

        int[] temp = new int[right - left + 1];

        int tempJ = j;
        for(int tempI = i; tempI <= mid; ++tempI) {
            while(tempJ <= right && nums[tempI] > nums[tempJ] * 2L) {
                tempJ++;
            }

            reverse += tempJ - j;
        }

        while(i <= mid && j <= right) {
            if(nums[i] <= nums[j]) {
                temp[index] = nums[i];
                i++;
            } else {
                temp[index] = nums[j];
                j++;
            }

            index++;
        }

        while(i <= mid) {
            temp[index] = nums[i];
            i++;
            index++;
        }

        while(j <= right) {
            temp[index] = nums[j];
            j++;
            index++;
        }

        for(int current = 0; current < temp.length; ++current) {
            nums[left + current] = temp[current];
        }

        return reverse;
    }

    private long mergeSort(int[] nums, int left, int right) {

        // base case
        if(left >= right) {
            return 0; // no further elements to process
        }

        long inversions = 0;

        // lets divide the array into two halves
        int mid = left + (right - left) / 2;

        // divide the left half and get its inversion
        inversions += mergeSort(nums, left, mid);

        // divide the right half and get its inversion
        inversions += mergeSort(nums, mid + 1, right);

        // merge both the halves and get their cross reverse pairs count
        inversions += mergeAndCount(nums, left, mid, right);

        return inversions;
    }

    public int reversePairs(int[] nums) {
        return (int) mergeSort(nums, 0, nums.length - 1);
    }
}