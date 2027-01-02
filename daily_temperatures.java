class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
                int n = temperatures.length;
                int[] info = new int[71];
                int[] ans = new int[n];
                for (int i=n-1;i>-1;i--){
                        Arrays.fill(info, 0, temperatures[i]-30, i);
                        if (i!=n-1){
                                ans[i] = Math.max(0, info[temperatures[i]-30] - i);
                        }
                }
                return ans;
        }

}
