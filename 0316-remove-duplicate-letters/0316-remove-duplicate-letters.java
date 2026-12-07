class Solution {
    public String removeDuplicateLetters(String s) {
        Stack<Character>st  = new Stack<>();
        int n = s.length();
        int[] lastIndex = new int[26];
        for(int i =0;i<n;i++){
            char ch = s.charAt(i);
            lastIndex[ch-'a']=i;
        }
        boolean[] visited = new boolean[26];
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(visited[ch-'a']) continue;
            while(!st.isEmpty() && st.peek() > ch && i<lastIndex[st.peek()-'a']){
                visited[st.pop() -'a'] = false;
            }
            st.push(ch);
            visited[ch-'a'] = true;
        }

        StringBuilder sb = new StringBuilder();
        for(char a : st){
            sb.append(a);
        }
        return sb.toString();
    }
}