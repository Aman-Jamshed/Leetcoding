class Solution {
    public String reverseWords(String s) {
        //  Approach 3
        String arr[] = s.split(" ");
        StringBuilder res = new StringBuilder();

        for(int i= arr.length-1; i>=0; i--){
            if(arr[i].length() == 0){
                continue;
            }

            //word

            if(res.length() == 0){
                res.append(arr[i]);
            }else{
                res.append(" ");
                res.append(arr[i]);
            }
        }

        return res.toString();



        // Approach 2
        //  String arr[] = s.split(" ");
        //  String res = "";

        // for(int i= arr.length-1; i>=0; i--){
        //     if(arr[i].length() == 0){
        //         continue;
        //     }

        //     //word

        //     if(res.length() == 0){
        //         res += arr[i];
        //     }else{
        //         res +=  " " + arr[i];
        //     }
        // }

        // return res;




        // Approach1------------------------------------------- 
        //     int n = s.length();
        //     int i = 0;
        //     String result = new String();

        //     while ( i < n){
        //         while( i< n && s.charAt(i) == ' '){
        //            i++;
        //         }
        //         if(i >= n) break;
        //         int j = i+1;

        //         while( j< n && s.charAt(j) != ' '){
        //             j++;
        //         }

        //         String sub = s.substring(i, j);
        //         System.out.println(sub);
        //         if(result.length() == 0){
        //             result = sub;
        //         }else{
        //                 result = sub + " " + result;
        //         }
        //         i = j+1;
        //     } 
        //    return result;
        // ----------------------------------------------------


    }
}