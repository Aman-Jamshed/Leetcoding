class Solution {
    public int lengthOfLastWord(String s) {
        // APPROACH 2
        s = s.trim();
        int count = 0;

        for(int i = s.length() - 1; i>=0; i--){
            if(s.charAt(i) == ' '){
                return count;
            }
            count++;
        }
 
        // APPROACH 1
        // if(s.length() == 1){
        //     return 1;
        // }

        // int last = s.length() - 1;
        // int count = 0;

        // while(s.charAt(last) == ' '){
        //     last--;
        // }

        // while(last>-1 && s.charAt(last) != ' '){
        //     count++;

        //     last--;
        // }

        return count;
        
    }
}