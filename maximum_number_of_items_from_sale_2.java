class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int siz = items.length;
        int[] factors = new int[siz+1];
        int[] gain = new int[siz+1];
        int max_factor = Integer.MIN_VALUE;
        int result = 0;
        boolean[] visited = new boolean[siz+1];

        for (int[] item:items){
            factors[item[0]]++;
            if (item[0]>max_factor){
                max_factor = item[0];
            }
        }
        for (int[] item:items){
            if (visited[item[0]]){
                continue;
            }
            int start = item[0];
            int mult2 = start;
            int mult = 2;
            while (mult2<=max_factor){
                gain[item[0]] += factors[mult2];
                mult2 = start*(mult);
                mult++; 
            }
            gain[item[0]] -= 1;
            visited[item[0]] = true;
        }
        Arrays.sort(items, (a,b) -> Integer.compare(a[1], b[1]));
        int i=0;
        while (budget>0){
            
            if (i>=siz){
                break;
            }
            if (items[i][1]>2*items[0][1]){
                break;
            }
            int max_buy = Math.min(gain[items[i][0]], budget / items[i][1]);
            result += max_buy + Math.min(max_buy, gain[items[i][0]]);
            budget -= max_buy*items[i][1];
            i++;
        }
        result += budget/items[0][1];

        return result;
    }

}
