class Solution {
    public String longestPalindrome(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i++){
            for(int j=i+1;j<=s.length();j++){
               String st =  s.substring(i,j);
                if(IsPalindrome(st)){
                    if(st.length()>sb.length()){
                        sb = new StringBuilder(st);
                    }
                }
            }
        }
        return sb.toString();
    }
    public boolean IsPalindrome(String s){
        int i=0;
        int j = s.length()-1;
        while(i<j){
            if(s.charAt(i)!=s.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
    }
}