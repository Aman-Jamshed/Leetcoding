class Solution {
    public boolean rotateString(String s, String goal) {
        // if (s.length() != goal.length()) {
        //     return false;
        // }


        // String t = s;
        // int st = 0;
        // int e = t.length()-1;
        
        // for (int i = 0; i < s.length(); i++) {
        //     String rev = reverse(t, st, e);
        //     rev = reverse(rev, st, e - 1);
        //     System.out.println(rev);

        //     if (rev.equals(goal)) {
        //         return true;
        //     }
        //     t = rev;
        // }

        // return false;

        // return (s + s).contains(goal);

        return (s.length() == goal.length() && (s+s).contains(goal));
        
    }

    // String reverse(String str, int s, int e){
    //     char[] arr = str.toCharArray();

    //     while(s < e){
    //         char temp = arr[s];
    //         arr[s] = arr[e];
    //         arr[e] = temp;

    //         s++;
    //         e--;
    //     }

        


    //     return new String(arr);
    // }
}