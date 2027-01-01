class Solution {
    public int diagonalSum(int[][] mat) {
        int sum = 0;
        int n = mat.length;
        for (int i = 0; i < mat.length; i++) {
            if (n % 2 == 0) {
                sum += mat[i][i];
                sum += mat[i][n - i - 1];
            } else {
                sum+=mat[i][i];
                    if (i!=(mat.length-i-1)) {
                        sum += mat[i][n - i - 1];
                    }
            }
        }
        return sum;
    }
}