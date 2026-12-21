class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
      HashMap<Integer,Integer> map = new HashMap<>();
      int prefix =0;
      for(int i=0;i<nums.length;i++)
      {
        prefix +=nums[i];
        int rem = prefix%k;
        if(rem ==0 && i>=1)
        return true;
         if(map.containsKey(rem))
         {
            if(i-map.get(rem) >=2)
            return true;
         }
         else 
         map.put(rem,i);
      }
    return false;  
    }
}