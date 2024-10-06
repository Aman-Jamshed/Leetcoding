class Solution {
    public boolean isValid(String s) {

        Stack<Character> st = new Stack<>();

        for(int i=0; i<s.length(); i++){

            // if stack is empty push in it
            if(st.size() == 0){
                st.push(s.charAt(i));
                continue;
            }

            // If it is open bracket just push in stack 
            if(s.charAt(i) == '(' || s.charAt(i) == '[' || s.charAt(i) == '{'){
                st.push(s.charAt(i));

            }else{   // if it is close bracket then 
                if(s.charAt(i) == ')'){
                    if(st.peek() == '('){
                        st.pop();
                    }else{
                        return false;
                    }

                }else if(s.charAt(i) == ']'){
                    if(st.peek() == '['){
                        st.pop();
                    }else{
                        return false;
                    }

                }else{//s.charAt(i) == "}"
                    if(st.peek() == '{'){
                        st.pop();
                    }else{
                        return false;
                    }

                }
            }
        }

        if(st.size() == 0){
            return true;
        }else{
            return false;
        }
        
    }
}