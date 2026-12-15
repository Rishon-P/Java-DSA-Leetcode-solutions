class Solution {
        public int countPyramids(int[][] grid){
                int m = grid.length;
                if (m==1){
                    return 0;
                }
                int n = grid[0].length;
                int total = 0;
                int total1 = 0;
                int[][] dp = new int[m][n];
                int[][] dp1 = new int[m][n];
                for (int i=1;i<n-1;i++){
                        if ((grid[m-1][i-1] == 1) && (grid[m-1][i+1] == 1) && (grid[m-1][i] == 1) && (grid[m-2][i] == 1)){
                                dp[m-2][i] = 2;
                                total += dp[m-2][i] - 1;
                        }
                }
                for (int i=m-3;i>=0;i--){
                        for (int j=1;j<n-1;j++){
                                if (j==1 || j==n-1){
                                        if ((grid[i+1][j-1] == 1) && (grid[i+1][j+1] == 1) && (grid[i+1][j] == 1) && (grid[i][j] == 1)){
                                                dp[i][j] = 2;
                                                total++;
                                        } else {
                                                dp[i][j] = 0;
                                        }
                                } else {
                                        if ((dp[i+1][j-1]!=0) && (dp[i+1][j+1]!=0) && (grid[i+1][j]==1) && (grid[i][j]==1)){
                                                dp[i][j] = Math.min(dp[i+1][j-1], dp[i+1][j+1]) + 1;
                                                total += dp[i][j] - 1;
                                        } else {
                                                if ((grid[i+1][j-1] == 1) && (grid[i+1][j+1] == 1) && (grid[i+1][j] == 1) && (grid[i][j] == 1)){
                                                        dp[i][j] = 2;
                                                        total++;
                                                } else {
                                                        dp[i][j] = 0;
                                                }
                                        }
                                }
                        }
                }
                for (int i=1;i<n-1;i++){
                        if ((grid[0][i-1] == 1) && (grid[0][i+1] == 1) && (grid[0][i] == 1) && (grid[1][i] == 1)){
                                dp1[1][i] = 2;
                                total1 += dp1[1][i] - 1;
                        }
                }
                for (int i=2;i<m;i++){
                        for (int j=1;j<n-1;j++){
                                if (j==1 || j==n-1){
                                        if ((grid[i-1][j-1] == 1) && (grid[i-1][j+1] == 1) && (grid[i-1][j] == 1) && (grid[i][j] == 1)){
                                                dp1[i][j] = 2;
                                                total1++;
                                        } else {
                                                dp1[i][j] = 0;
                                        }
                                } else {
                                        if ((dp1[i-1][j-1]!=0) && (dp1[i-1][j+1]!=0) && (grid[i-1][j]==1) && (grid[i][j]==1)){
                                                dp1[i][j] = Math.min(dp1[i-1][j-1], dp1[i-1][j+1]) + 1;
                                                total1 += dp1[i][j] - 1;
                                        } else {
                                                if ((grid[i-1][j-1] == 1) && (grid[i-1][j+1] == 1) && (grid[i-1][j] == 1) && (grid[i][j] == 1)){
                                                        dp1[i][j] = 2;
                                                        total1++;
                                                } else {
                                                        dp1[i][j] = 0;
                                                }
                                        }
                                }
                        }
                }
                return total1 + total;
        }
}
