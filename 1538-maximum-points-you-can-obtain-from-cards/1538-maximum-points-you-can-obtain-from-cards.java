class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int lsum = 0;
        int rsum = 0;
        for(int i=0; i<=k-1; i++){
            lsum = lsum + cardPoints[i];
        }

        int maxsum = lsum;
        int ridx = cardPoints.length-1;

        for(int j = k-1; j>=0; j--){
            lsum = lsum - cardPoints[j];
            rsum = rsum + cardPoints[ridx];

            maxsum = Math.max(maxsum , lsum+rsum);
            ridx--;
        }

        return maxsum;
        
    }
}