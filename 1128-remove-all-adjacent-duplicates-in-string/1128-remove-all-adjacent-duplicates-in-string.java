class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> st = new Stack<>();

        for(int i=0; i<s.length(); i++){
            if(st.size() == 0){
                st.push(s.charAt(i));
                continue;
            }

            if(st.peek() == s.charAt(i)){
                st.pop();
            }else{
                st.push(s.charAt(i));
            }
        }

        char[] ans = new char[st.size()];

        for(int i=ans.length-1; i>=0; i--){
            ans[i] = st.pop();
        }

        String str = new String(ans);
        return str;
        
    }
}