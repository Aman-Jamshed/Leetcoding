class Solution {
    public int subarrayGCD(int[] nums, int k) {
        int n = nums.length;
        int count = 0;
        for(int i=0; i<n ; i++){
            int ans = 0;
            for(int j=i; j<n; j++){
                ans = gcd(ans, nums[j]);

                if(ans < k){
                    break;
                }

                if(ans == k){
                    count++;
                }
            }
            
        }

        return count;    
    }

    int gcd(int a, int b){
        if(a == 0){
            return b;
        }

        int temp = gcd(b%a, a);

        return temp;
    }
}