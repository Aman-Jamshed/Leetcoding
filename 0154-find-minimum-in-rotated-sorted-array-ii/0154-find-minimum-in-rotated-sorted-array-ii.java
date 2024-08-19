class Solution {
    public int findMin(int[] nums) {
        int low = 0;
        int high = nums.length - 1;

        int ans = -1;

        while(low <= high){
            int mid = low + (high - low)/2;

            if(nums[low] == nums[mid]  && nums[mid] == nums[high]){
                low++;
                high--;

                if(ans == -1 || nums[mid] < nums[ans]){
                    ans = mid;
                }
            }else if(nums[mid] <= nums[high]){

                if(ans == -1 || nums[mid] < nums[ans]){
                    ans = mid;
                }

                high = mid - 1;

            }else{

                if(ans == -1 || nums[low] < nums[ans]){
                    ans = low;
                }

                low = mid + 1;

            }
        }

        return nums[ans];
        
    }
}