class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int maxElement = weights[0];
        int sumOfAllElements = weights[0];
        for(int i=1; i<weights.length; i++){
            if(weights[i] > maxElement){
               maxElement= weights[i];
            }
            sumOfAllElements = sumOfAllElements + weights[i];

        }
        int low = maxElement;
        int high = sumOfAllElements;
        int ans = 0;

        while(low <= high){
            int m = low + (high-low)/2;

            int reqdays = calculate(weights, m);

            if(reqdays <= days){
                ans = m;
                high = m-1;
               
            }else{
                low  = m+1;
            }
        }

        return ans;
     
    }

    int calculate(int[] weights, int m){
        int days = 1;
        int sum = 0;

        for(int w : weights){
            if(sum + w > m){
               days++;
               sum = 0;
            }

            sum  = sum + w;
        }

        return days;
    }
}