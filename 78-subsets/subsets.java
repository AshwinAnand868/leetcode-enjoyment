class Solution {

    private void helper(List<List<Integer>> result, int[] nums,
                        List<Integer> temp, int index) {

        if (index == nums.length) {
            result.add(new ArrayList<>(temp));
            return;
        }

        // Take case
        temp.add(nums[index]);
        helper(result, nums, temp, index + 1);
        temp.remove(temp.size() - 1);

        // Skip case
        helper(result, nums, temp, index + 1);
    }

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();

        helper(result, nums, new ArrayList<>(), 0);

        return result;
    }
}