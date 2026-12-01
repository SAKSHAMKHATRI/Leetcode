class Solution {
    public int minMoves(int[] nums) {
        int max = nums[0];
        for(int i=0;i<nums.length;i++){
            if(max>nums[i]) max = nums[i];
        }
        int total =0;
        for(int i=0;i<nums.length;i++){
            total = total + nums[i] - max;
        }
        return total;
    }
}