//Approach1: sort and then take left and right ,if left+right>target then move right-- and if left+right<target move left++ else return then left and right.
//Approach2: hashmap:
class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if (map.containsKey(complement)) {
                return new int[] {map.get(complement), i};
            }

            else map.put(nums[i], i);
        }

        return new int[] {};
    }
}