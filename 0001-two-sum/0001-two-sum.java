class Solution {
    public int[] twoSum(int[] nums, int target) {
       int[] list = new int[2];
       int n = nums.length;

       
       for(int i=0; i<n; i++){
        for(int j=i+1; j<n; j++){
            if(nums[i]+nums[j] == target){
                list[0] = i;
                list[1] = j;
                break;
            }
        }
       }

       return list;
        
    }
}