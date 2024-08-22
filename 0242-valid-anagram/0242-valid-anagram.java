class Solution {
    public boolean isAnagram(String s, String t) {
        // char[] sChars = s.toCharArray();
        // char[] tChars = t.toCharArray();

        // Arrays.sort(sChars);
        // Arrays.sort(tChars);

        // return Arrays.equals(sChars, tChars);


        // Approach2
        if(s.length() != t.length()){
            return false;
        }

        int len = s.length();

        int freq[] = new int[26];

        int idxA = 0;
        int idxB = 0;

        while(idxA < len && idxB < len){
            char charA = s.charAt(idxA);
            int freqA = charA - 97;

            freq[freqA] += 1;



            char charB = t.charAt(idxB);
            int freqB = charB - 97;
            freq[freqB] -= 1;

            idxA++;
            idxB++;

        }

        for(int i=0; i<26; i++){
            if(freq[i] != 0){
                return false;
            }
        }

        return true;  
    }
}