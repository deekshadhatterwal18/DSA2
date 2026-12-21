class Solution {
    public int subarraySum(int[] nums, int k) {
       int count=0;
       HashMap<Integer, Integer> map = new HashMap<>();
       map.put(0, 1);
       int presum=0;
       for(int j=0;j<nums.length;j++){
          presum=presum+nums[j];
          int val=presum-k;
          if(map.containsKey(val)){
            count=count+map.get(val);
          }
          map.put(presum,map.getOrDefault(presum,0)+1);
       }
       return count;
    }
}