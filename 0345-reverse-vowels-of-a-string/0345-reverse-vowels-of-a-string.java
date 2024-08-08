// class Solution {
//     public String reverseVowels(String s) {
        
//         if(s.length() == 1){
//             return s;
//         }

        
//         char[] schar = s.toCharArray();
//         int f = 0;
//         int e = s.length()-1;
//         String vow = "aeiouAEIOU";

      
//         while( f <= e){

//             if(vow.contains(Character.toString(schar[f])) == false || schar[f] == ' '){
//                 f++;
//             }

//             if(vow.contains(Character.toString(schar[e])) == false  || schar[e] == ' '){
//                 e--;
//             }

//             if(vow.contains(Character.toString(schar[f])) && vow.contains(Character.toString(schar[e]))){
//                 char temp = schar[f];
//                 schar[f] = schar[e];
//                 schar[e] = temp;

//             }



            

//             f++;
//             e--;



//         }

//         return new String(schar);
        
//     }
// }

class Solution {
    public String reverseVowels(String s) {
        if (s.length() <= 1) {
            return s;
        }

        char[] schar = s.toCharArray();
        int f = 0;
        int e = s.length() - 1;
        String vow = "aeiouAEIOU";

        while (f < e) {
            // Move `f` forward if schar[f] is not a vowel or is a space
            while (f < e && (!vow.contains(Character.toString(schar[f])) || schar[f] == ' ')) {
                f++;
            }
            
            // Move `e` backward if schar[e] is not a vowel or is a space
            while (f < e && (!vow.contains(Character.toString(schar[e])) || schar[e] == ' ')) {
                e--;
            }

            // Swap the vowels at positions `f` and `e`
            if (f < e) {
                char temp = schar[f];
                schar[f] = schar[e];
                schar[e] = temp;
                f++;
                e--;
            }
        }

        return new String(schar);
    }
}
