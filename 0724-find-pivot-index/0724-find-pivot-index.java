class Solution {
    public int pivotIndex(int[] nums) {
       int leftSum =0;
       int totalSum =0;
       int n = nums.length;
       for(int i=0;i<n;i++){
            totalSum+=nums[i];
       } 
       for(int i=0;i<n;i++){
            int rightSum=0;
            rightSum = totalSum - leftSum - nums[i];
            if(leftSum==rightSum) return i;
            leftSum+=nums[i];
       }
       return -1;
    }
}