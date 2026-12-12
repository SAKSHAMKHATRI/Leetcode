class Solution {
    public int reverse(int x) {
        int n =0;
        int y =x;
        while(y!=0){
            int rem = y%10;
            if(n>Integer.MAX_VALUE/10 || (n==Integer.MAX_VALUE/10 && rem >7)) return 0;
            if(n<Integer.MIN_VALUE/10 || (n==Integer.MIN_VALUE/10 && rem <-8)) return 0;
            n = n*10+rem;
            y=y/10;
        }
        return n;
    }
}