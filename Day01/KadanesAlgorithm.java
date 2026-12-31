class Solution {
    public int maxSubArray(int[] nums) {
        int n = nums.length;
        if(n==0){
            return 0;
        }
        
        int maxSum =nums[0];
        int currentSum =nums[0];
        for(int i=1;i<n;i++){
            currentSum = Math.max(currentSum+nums[i] , nums[i]);
            maxSum = Math.max(maxSum, currentSum);
        }
        return maxSum;

    }
}