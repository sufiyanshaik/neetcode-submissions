class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] valid = new int[2];

        for (int i =0 ; i < nums.length-1; i ++){
            for (int j=i+1 ; j< nums.length; j++){
                // if(nums[i]==nums[j]){
                //     continue;
                // }
                 if(nums[i]+nums[j]== target){
                    valid[0]=i;
                    valid[1]=j;
                }
            }
        }
        return valid;
    }
}
