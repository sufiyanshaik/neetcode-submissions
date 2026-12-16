class Solution {
    public boolean isPalindrome(String s) {
        String str = getAlphaNumeric(s);

        int i =0,j=str.length()-1;
        while(i<j){
            if(str.charAt(i)!=str.charAt(j)){
                return false;
            }
            else{
                i++;j--;
            }
        }
        return true;
    }

    String getAlphaNumeric(String s){
        StringBuilder sb = new StringBuilder(s.length());

        for( int i  =0 ; i < s.length(); i++){
            char c = s.charAt(i);
            if(Character.isLetterOrDigit(c)){
                sb.append(c);
            }

        }
        return sb.toString().toLowerCase();
    }

    
}
