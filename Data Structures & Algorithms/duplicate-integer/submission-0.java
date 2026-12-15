class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> intSet = new HashSet<>();

        for(int i : nums){
            if(intSet.contains(i)){
                return true;
            }
            intSet.add(i);
        }
        return false;
    }
}