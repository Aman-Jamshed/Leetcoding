class Solution {
    public int strStr(String haystack, String needle) {
        
        // if(haystack.contains(needle)){
        //     char n = needle.charAt(0);

        //     for(int i=0; i<haystack.length(); i++){
        //         if((haystack.charAt(i)) == n){
        //             return i;
        //         }
        //     }
        // }

        return haystack.indexOf(needle);
    }
}