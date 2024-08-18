class Solution {
    public int[] searchRange(int[] nums, int target) {
        int[] ans = {-1 , -1};
        int left = binarySearch(nums, target, true);
        int right = binarySearch(nums, target, false);

        ans[0] = left;
        ans[1] = right;

        return ans;

    }    

    int binarySearch(int[] nums, int target, boolean isSearchingLeft){

        int s = 0;
        int e = nums.length - 1;
        int idx = -1;

        while(s <= e){
            int mid =  s + (e-s)/2;

            if(nums[mid] < target){
                s = mid + 1;
            }else if(nums[mid] > target){
                e = mid - 1;
            }else{
                 // nums[mid] == target
                 idx = mid;

                 if(isSearchingLeft){
                    e = mid - 1;

                 }else{
                    s = mid + 1;
                 }
            }
        }

        
        return idx; 
    }








    
}