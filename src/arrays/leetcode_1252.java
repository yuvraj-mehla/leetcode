package arrays;

public class leetcode_1252 {
    public static void main(String[] args) {

        int a = 2;
        int b = 3;
        int[][] index = {
                {0,1},
                {1,1}
        };
        System.out.println(oddCells(a, b, index));

    }
    static int oddCells(int m, int n, int[][] indices){
        int[][] ans = new int[m][n];
        int count = 0;
        for (int i = 0; i < indices.length; i++ ){
            for (int j = 0; j < n; j++ ){
                ans[indices[i][0]][j]++;
            }
            for (int j = 0; j < m; j++ ){
                ans[j][indices[i][1]]++;
            }
        }
        for (int i = 0; i < m; i++){
            for (int j = 0; j < n; j++){
                if (ans[i][j] % 2 != 0){
                    count++;
                }
            }
        }
        return count;
    }
}
