class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {



        HashMap<String, List<String>> strMap = new HashMap<>();

        for(String s : strs){
            if(!strMap.containsKey(getStringInOrder(s))){
                strMap.put(getStringInOrder(s), new ArrayList<String>());
                strMap.get(getStringInOrder(s)).add(s);
            }else{
                strMap.get(getStringInOrder(s)).add(s);
            }
        }

        return new  ArrayList<>(strMap.values());
        
    }

    private static String getStringInOrder(String str){
        char[] s= str.toCharArray();
        Arrays.sort(s);
        return new String(s);
    }

    
}
