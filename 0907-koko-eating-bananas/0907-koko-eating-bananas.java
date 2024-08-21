class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int low = 1;
        int high = findMax(piles);

        while( low <= high){
            int mid = low + (high-low)/2;

            int totalhrs = totalHr(piles, mid);

            if(totalhrs <= h){
                high = mid - 1;
            } else {
                low = mid+1;
            }
        }

        return low;
    }

    int findMax(int[] arr){
        int max = arr[0];

        for(int i=0; i< arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }

        return max;
    }

    int totalHr(int[] arr, int hr){
        int tothr = 0;

        for(int i=0; i<arr.length; i++){
            tothr += Math.ceil((double)arr[i]/(double)hr);
        }
        return tothr;
    }
}