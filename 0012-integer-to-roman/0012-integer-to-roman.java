class Solution {
    public String intToRoman(int num) {
        
        int[] numb =  {1000, 900, 500, 400, 100, 90, 50, 40, 10 ,9, 5, 4, 1};
        String[] romanNumbers =  {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

        StringBuilder sb = new StringBuilder();
        int idx = 0;

        while(num > 0){
            if(num >= numb[idx]){
                sb.append(romanNumbers[idx]);
                num = num - numb[idx];
            }else{
                idx++;
            }
        }

        return sb.toString();

    }
}