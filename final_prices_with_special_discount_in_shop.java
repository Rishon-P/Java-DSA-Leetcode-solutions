class Solution {
    public int[] finalPrices(int[] prices) {
                int n = prices.length;
                int[] discounted = new int[n];
                boolean discounted_found = false;
                for (int i=0;i<n;i++){
                        discounted_found = false;
                        for (int j=i+1;j<n;j++){
                                if (prices[i]>=prices[j]){
                                        discounted[i] = prices[i]-prices[j];
                                        discounted_found = true;
                                        break;
                                }
                        }
                        if (!discounted_found){
                                discounted[i] = prices[i];
                        }
                }
                return discounted;
        }
}
