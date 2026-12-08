class Solution {
    public void setZeroes(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[][]helper = new int [m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                helper[i][j]= matrix[i][j];
            }
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(helper[i][j]==0){
                    for(int a=0;a<n;a++){
                        matrix[i][a]=0;
                    }
                    for(int b=0;b<m;b++){
                        matrix[b][j]=0;
                    }
                }
            }
        }
        
    }
}