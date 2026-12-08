class Solution {

    public void trans(int[][] matrix) {

        int n = matrix.length;

        for(int i = 0; i < n; i++) {

            for(int j = i + 1; j < n; j++) {

                int temp = matrix[i][j];

                matrix[i][j] = matrix[j][i];

                matrix[j][i] = temp;
            }
        }
    }

    public void reverse(int[][] matrix) {

        int n = matrix.length;

        for(int i = 0; i < n; i++) {

            int left = 0;
            int right = n - 1;

            while(left < right) {

                int temp = matrix[i][left];

                matrix[i][left] = matrix[i][right];

                matrix[i][right] = temp;

                left++;
                right--;
            }
        }
    }

    public void rotate(int[][] matrix) {

        trans(matrix);

        reverse(matrix);
    }
}