class Solution {
    public boolean isAnagram(String s, String t) {
        if(!(s.length()==t.length())){
            return false;
        }
        Map<Character,Long> charMapS = s.chars()
            .mapToObj(c -> (char) c)
            .collect(Collectors.groupingBy(c -> c, Collectors.counting()));

        Map<Character,Long> charMapT = t.chars()
            .mapToObj(c -> (char) c)
            .collect(Collectors.groupingBy(c -> c, Collectors.counting()));


        for( char c : s.toCharArray()){
            if(!charMapS.get(c).equals(charMapT.get(c))){
                return false;
            }
        }
        return true;
        

    }
}
