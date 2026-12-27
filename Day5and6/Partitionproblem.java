import java.util.*;

class Solution {

    public int subArray(int[] nums, int sum) {

        int total = 0;
        int subarrays = 1;

        for (int num : nums) {

            if (total + num > sum) {
                subarrays++;
                total = num;
            } else {
                total += num;
            }
        }

        return subarrays;
    }

    public int splitArray(int[] nums, int k) {

        int low = 0;
        int high = 0;

        for (int num : nums) {
            low = Math.max(low, num);
            high += num;
        }

        while (low <= high) {

            int mid = low + (high - low) / 2;

            int noSub = subArray(nums, mid);

            if (noSub > k) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return low;
    }
}