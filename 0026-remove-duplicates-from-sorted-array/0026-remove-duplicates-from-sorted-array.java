class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        int[] eans = new int[nums.length];
        int count = 0;
        eans[0] = nums[0];
        int i = 0;
        int j = 1;
        while(j < n){
            if(nums[i] == nums[j]){
                j++;
            }else{
                count++;
                eans[count] = nums[j];
                i = j;
                j++;
            }
        }

        for (int k = 0; k <= count; k++) {
            nums[k] = eans[k];
        }

        return count+1;
        
    }

   
}