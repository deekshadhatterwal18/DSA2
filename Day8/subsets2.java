import java.util.*;

class Solution {
    public void func(int ind, int[] nums, List<Integer> subsets, List<List<Integer>> ans) {
        if (ind == nums.length) {
            ans.add(new ArrayList<>(subsets));
            return;
        }

        subsets.add(nums[ind]);
        func(ind + 1, nums, subsets, ans);
        subsets.remove(subsets.size() - 1);

        while (ind + 1 < nums.length && nums[ind] == nums[ind + 1]) {
            ind++;
        }

        func(ind + 1, nums, subsets, ans);
    }

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        func(0, nums, new ArrayList<>(), ans);
        return ans;
    }
}