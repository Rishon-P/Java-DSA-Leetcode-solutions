class Solution {
        public int[][] findFarmland(int[][] land) {
                int m = land.length;
                int n = land[0].length;
                boolean[][] visited = new boolean[m][n];
                ArrayList<int[]> ans = new ArrayList<>();
                for (int i=0;i<m;i++){
                        for (int j=0;j<n;j++){
                                if (!visited[i][j] && land[i][j]==1){
                                        dfs_r(visited, ans, i, j, land, m, n);
                                        visited[i][j] = true;
                                }
                        }
                }
                return ans.toArray(new int[ans.size()][]);
        }

        void dfs_r(boolean[][] visited, ArrayList<int[]> ans, int i, int j, int[][] land, int m, int n){
                int min_i = i;
                int min_j = j;
                int max_i = i;
                int max_j = j;
                while (i+1<m && land[i+1][j] == 1){
                        i++ ;
                        visited[i][j] = true;
                }
                max_i = i;
                while (j+1<n && land[i][j+1] ==1 ){
                        j++;
                        visited[i][j] = true;
                }
                max_j = j;
                for (int r = min_i;r<=max_i;r++){
                        for (int s = min_j;s<=max_j;s++){
                                visited[r][s] = true;
                        }
                }
                int[] arr = new int[4];
                arr[0] = min_i;
                arr[1] = min_j;
                arr[2] = max_i;
                arr[3] = max_j;
                ans.add(arr);
        }

}
