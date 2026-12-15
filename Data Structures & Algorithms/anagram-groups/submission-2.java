class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        // List<List<String>> grp = new ArrayList<>();
        Map<String,List<String>> grpMap= new HashMap<>();

        for( String str : strs){
            int[] count = new int[26];
            for( char c : str.toCharArray() ){
                count[c-'a']++;
            }
            String key =  Arrays.toString(count);

            grpMap.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }

        return new ArrayList<>(grpMap.values());
        
    }
}
