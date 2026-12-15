class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for( int i : nums){
            set.add(i);
        }
        int best = 0;
        for (int num : nums){
            int length =1;
            if(!set.contains(num-length))
                while( set.contains(num +length)){
                    length++;
                }
            best = Math.max(best, length);
        }
        return best;
    }
}
