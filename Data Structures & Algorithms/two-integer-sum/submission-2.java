class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> seen = new HashMap<Integer,Integer>();
        
        for( int i =0 ; i < nums.length ; i++){
            int dif = target-nums[i];
            if(seen.containsKey(dif)){
                return new int[]{seen.get(dif),i};
            }
            seen.put(nums[i], i);
        }
        return null;
    }
}
