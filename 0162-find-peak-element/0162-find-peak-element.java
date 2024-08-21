class Solution {
    public int findPeakElement(int[] nums) {
        int ans = 0;
        int n = nums.length;

        if(nums.length == 1){
            return 0;

        }

        if(nums.length == 2){
            if(nums[0] > nums[1]){
                ans = 0;
            }else{
                ans = 1;
            }
        }

        if(nums[n -1] > nums[n-2] ){
            ans = n-1;
        }



        for(int i=1; i<nums.length-1; i++){
            if(nums[i] > nums[i-1] && nums[i] > nums[i+1]){
                ans = i;
                break;
            }

        }

        return ans;
        
    }
}