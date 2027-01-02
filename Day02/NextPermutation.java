class Solution {
    public void nextPermutation(int[] nums) {
        int n = nums.length;
        int w =-1;
        for(int i=n-2;i>=0;i--){
            if(nums[i]< nums[i+1]){
                w=i;
                break;
            }
        }

        if(w != -1){
            for(int i= n-1;i>w;i--){
                if(nums[i] > nums[w]){
                    int temp = nums[i];
                    nums[i] = nums[w];
                    nums[w] = temp;
                    break;
                }
            }
            
        }
        int left = w+1;
        int right = n-1;
        while(left<right){
            int temp = nums[left];
            nums[left]= nums[right];
            nums[right]= temp;

            left++;
            right--;
        }
    }
}