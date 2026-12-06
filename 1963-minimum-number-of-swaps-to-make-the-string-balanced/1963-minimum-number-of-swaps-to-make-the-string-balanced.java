// unmatched opening brackets ki count se directly answer calculate kar sakte hain.
class Solution {
    public int minSwaps(String s) {
        int count=0;
        Stack<Character>st= new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch=='[') st.push(ch);
            else{
                if(!st.isEmpty()) st.pop();
            }
        }
        int n =st.size();
        return (n+1)/2;

    }
}