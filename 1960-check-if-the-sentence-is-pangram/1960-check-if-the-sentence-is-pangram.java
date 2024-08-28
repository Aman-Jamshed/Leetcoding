class Solution {
    public boolean checkIfPangram(String sentence) {
        if(sentence.length() < 26){
            return false;
        }
        char[] alphaArray = new char[26];

        for (int i = 0; i < alphaArray.length; i++) {
            alphaArray[i] = '-'; // Using '-' as a placeholder
        } 

        for(int i = 0; i<sentence.length(); i++){
            char ch = sentence.charAt(i);
            int idx = ch - 'a';
            alphaArray[idx] = ch;
        }

        for(int j = 0; j<alphaArray.length; j++){
            if(alphaArray[j] == '-'){
                return false;
            }
        }

        return true;


        
    }
}