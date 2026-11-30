class Solution {
    public String customSortString(String order, String s) {
        StringBuilder st = new StringBuilder();
        HashSet<Character> st1 = new HashSet<>();
        for(int i=0;i<order.length();i++) st1.add(order.charAt(i));

        for(int i=0;i<order.length();i++){
           for(int j=0;j<s.length();j++){
            if(order.charAt(i)==s.charAt(j)) st.append(s.charAt(j));
           }
        }
        for(int i=0;i<s.length();i++){
            if(!st1.contains(s.charAt(i))) st.append(s.charAt(i));
        }
        return st.toString();
    }
}