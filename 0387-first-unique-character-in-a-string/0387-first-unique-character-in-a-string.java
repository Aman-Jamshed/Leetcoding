class Solution {
    public int firstUniqChar(String s) {

        LinkedHashMap<Character, Integer> charCount = new LinkedHashMap<>();

        for(char c: s.toCharArray()){
            if(charCount.containsKey(c)){
                charCount.put(c, charCount.get(c) + 1);

            }else{
                charCount.put(c, 1);

            }

        }

        // for (Map.Entry<Character, Integer> entry : charCount.entrySet()) {
        //     System.out.println(entry.getKey() + ": " + entry.getValue());
        // }

        char ans = ' ';
        for(Character k: charCount.keySet()){
            if(charCount.get(k) == 1){
                ans = k;
                break;

            }
        }


        int idx = -1;
        char[] res = s.toCharArray();
        for(int i=0; i<s.length(); i++){
            if(res[i] == ans){
                idx = i;
                break;
            }

        }

        return idx;
        
    }
}