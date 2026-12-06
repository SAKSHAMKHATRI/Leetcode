class Solution {
    public int[] dailyTemperatures(int[] t) {
        Stack<Integer>st = new Stack<>();
        int[] arr = new int[t.length];
        for(int i=0;i<t.length;i++){
            while(!st.isEmpty() && t[st.peek()]<t[i]){
                int peek = st.pop();
                arr[peek] = i - peek;
            }
            st.push(i);
        }
        return arr;
    }
}

// arr[previous index ] = i - previous index ;
// phle koi stack mein element nhi tha 
// 30 push hua 
// 30 < 40 
// compare then  arr[previous index ] = i - previous index
// [1,0,0,0] aise aise hota rhega