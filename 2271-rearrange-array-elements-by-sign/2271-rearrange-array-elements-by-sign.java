// class Solution {
//     public int[] rearrangeArray(int[] nums) {
        // int n = nums.length;

        // int[] positives = new int[n/2];
        // int[] negatives = new int[n/2];

        // int i=0;
        // int pcnt = 0;
        // int ncnt = 0;
        // while(i < n){
        //     if(nums[i] > 0){
        //         positives[pcnt] = nums[i];
        //         pcnt++;
        //     }else{
        //         negatives[ncnt] = nums[i];
        //         ncnt++;
        //     }

        //     i++;

        // }

        // int f =0;
        // int s =0;

        // for(int j=0; j<n; j++){
        //     if(j%2==0){
        //      nums[j] = positives[f];
        //      f++;

        //     }else{
        //         nums[j] = negatives[s];
        //         s++;

        //     }

        // }

        // return nums;
      
//     }
// }


class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n = nums.length;

        int[] ans = new int[n];

        int p1 = 0;
        int p2 = 1;

        for(int i=0; i<n; i++){
            if(nums[i] > 0){
                ans[p1] = nums[i];
                p1 += 2;
            }else{
                ans[p2] = nums[i];
                p2 += 2;
            }
        }

        return ans;

    }
}