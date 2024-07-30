class Solution {
    public boolean isPalindrome(int x) {

        int reverse = reverse(x);

        if(reverse == x){
            return true;
        }else{
            return false;
        }
        
    }

    int reverse(int x){
        int ans = 0;

        
        while(x != 0){
            int rem = Math.abs(x) % 10;

            if(ans > Integer.MAX_VALUE /10 || (ans == Integer.MAX_VALUE /10 && rem > 7)){
                return 0;

            }

            if (ans < Integer.MIN_VALUE / 10 || (ans == Integer.MIN_VALUE / 10 && rem < -8)) {
                return 0;
            }

            ans = ans * 10 + rem;
            x = Math.abs(x)/10;
        }

        if(x < 0){
            ans  = ans * -1;
        }


        return ans;
    }
}