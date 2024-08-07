class Solution {
    public int lengthOfLastWord(String s) {
        if(s.length() == 1){
            return 1;
        }

        int last = s.length() - 1;
        int count = 0;

        while(s.charAt(last) == ' '){
            last--;
        }

        while(last>-1 && s.charAt(last) != ' '){
            count++;

            last--;
        }

        return count;
        
    }
}