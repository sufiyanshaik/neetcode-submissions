class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer,Integer> seen = new HashMap<>();
        for(int i = 0 ; i<nums.length; i++){
            if(!seen.containsKey(nums[i])){
              seen.put(nums[i],1);  
            }else{
            return true;}
        }
        return false;
    }
}