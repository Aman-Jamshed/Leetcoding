// class Solution {
//     public int missingNumber(int[] nums) {
//        int range = nums.length;
//        int i;
//        for(i=0; i<=range; i++){
//             Arrays.sort(nums);
//             boolean ans = isPresent(nums, i);

//             if(ans == false){
//                 break;
//             }
//        }

//        return i;
//     }

//     boolean isPresent(int[] nums, int target){
//         int s = 0;
//         int e = nums.length-1;

//         while(s < e){
//             int mid = s + (e-s)/2;

//             if(nums[mid] == target){
//                 return true;
//             }else if(target< nums[mid]){
//                 e = mid - 1;
//             }else{
//                 s = mid + 1;
//             }
//         }

//         return false;

//     }
// }

class Solution {
    public int missingNumber(int[] nums) {
        Arrays.sort(nums);
        for(int i = 0 ; i < nums.length; i++){
            if(nums[i] != i){
                return i;
            }
        }
        return nums.length;
    }
}