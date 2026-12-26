class Solution {

    private void helper(int[] nums, int n, int target, int sum,
                        int index, List<List<Integer>> result,
                        List<Integer> temp) {

        if(sum == target) {
            result.add(new ArrayList<>(temp));
            return;
        }

        if(index == n || sum > target) {
            return;
        }

        for(int i = index; i < n; ++i) {
            if(i > index && nums[i] == nums[i - 1]) continue;

            temp.add(nums[i]);

            helper(nums, n, target, sum + nums[i],
                   i + 1, result, temp);

            temp.remove(temp.size() - 1);
        }
    }

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {

        List<List<Integer>> result = new ArrayList<>();

        Arrays.sort(candidates);

        helper(candidates, candidates.length, target,
               0, 0, result, new ArrayList<>());

        return result;
    }
}