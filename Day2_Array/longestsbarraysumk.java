
class Solution {
    public int longestSubarray(int[] arr, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int res = 0;
        int prefSum = 0;
        map.put(0, -1);
        for (int i = 0; i < arr.length; i++) {
            prefSum += arr[i];
            // Check whether required prefix sum exists
            if (map.containsKey(prefSum - k)) {

                res = Math.max(
                    res,
                    i - map.get(prefSum - k)
                );
            }
            // Store only first occurrence
            if (!map.containsKey(prefSum)) {
                map.put(prefSum, i);
            }
        }
        return res;
    }
}
