class Solution {
    public int[] asteroidCollision(int[] a) {
        Stack<Integer>st = new Stack<>();
        int n = a.length;
        boolean shouldPush = true;
        for(int i=0;i<a.length;i++){
            shouldPush = true;
            while(!st.isEmpty() && st.peek()>0 && a[i]<0){
                int peek =  st.peek(); 
                if(peek == -a[i]){ // 8,-8
                    shouldPush=false;
                    st.pop();
                    break;
                }
                else if(peek < -a[i]){ // 5 , -10 
                    st.pop();
                }
                else{
                    shouldPush = false;
                    break;
                }
            }
            if(shouldPush) st.push(a[i]);
        }
        int j=0;
        int[] arr = new int[st.size()];
        for(int i:st){
            arr[j++]=i;
        }
        return arr;
    }
}

