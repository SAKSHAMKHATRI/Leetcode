class Solution {
    public String resultingString(String s) {
       Stack<Character>st = new Stack<>();
       StringBuilder ans = new StringBuilder();
       for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(!st.isEmpty() && (Math.abs(st.peek()-ch )==1 || Math.abs(st.peek()-ch)==25)){
                st.pop();
            }
            else st.push(ch);
       }
        for(char a : st){
            ans.append(a);
        }
        return ans.toString();
    }
}