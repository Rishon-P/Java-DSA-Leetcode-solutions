class Solution {
    public int bulbSwitch(int n){
                if (n==0){
                        return 0;
                } 
                if (n<=3){
                        return 1;
                }
                int odd_factor = 5;
                int itr = 3;
                int ans = 1;
                while (itr<n){
                        itr = itr + odd_factor ;
                        odd_factor += 2;
                        ans++;
                }
                return ans;
        }

}
