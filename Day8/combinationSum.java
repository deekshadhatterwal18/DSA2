import java.util.*;
2
3class Solution {
4    void getAllCombinations(int[] candidates, int target, int i, List<List<Integer>> ans, List<Integer> combin) {
5        if (i == candidates.length || target < 0) {
6            return;
7        }
8
9        if (target == 0) {
10            ans.add(new ArrayList<>(combin));
11            return;
12        }
13
14        // Include current element
15        combin.add(candidates[i]);
16        getAllCombinations(candidates, target - candidates[i], i, ans, combin); // Allow reuse of same index
17        combin.remove(combin.size() - 1); // Backtrack
18
19        // Skip current element
20        getAllCombinations(candidates, target, i + 1, ans, combin);
21    }
22
23    public List<List<Integer>> combinationSum(int[] candidates, int target) {
24        List<List<Integer>> ans = new ArrayList<>();
25        List<Integer> combin = new ArrayList<>();
26        getAllCombinations(candidates, target, 0, ans, combin);
27        return ans;
28    }
29}
30