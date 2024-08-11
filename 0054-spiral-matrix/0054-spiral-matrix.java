class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> list = new ArrayList<>();
        int m = matrix.length;
        int n =  matrix[0].length;

        int i=0;
        int j=0;
        int rstep = m-1;
        int cstep = n-1;

        while(rstep>=1 && cstep>=1){
             for(int k=0; k<cstep; k++){
                list.add(matrix[i][j]);
                j++;
             }

             for(int k=0; k<rstep; k++){
                list.add(matrix[i][j]);
                i++;
             }

             for(int k=0; k<cstep; k++){
                list.add(matrix[i][j]);
                j--;
             }

             for(int k=0; k<rstep; k++){
                list.add(matrix[i][j]);
                i--;
             }

             i++;
             j++;

             rstep = rstep-2;
             cstep = cstep-2;

        }

        if(rstep == 0){
            for(int k=0; k<cstep+1; k++){
                list.add(matrix[i][j]);
                j++;
            }

        }else if(cstep == 0){
             for(int k=0; k<rstep+1; k++){
                list.add(matrix[i][j]);
                i++;
            }

        }

        return list;
    }
}