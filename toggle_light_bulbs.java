class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
                boolean[] bulbs_arr = new boolean[101];
                List<Integer> ans = new ArrayList<>();
                for (int bulb:bulbs){
                        bulbs_arr[bulb] = !bulbs_arr[bulb];
                }
                for (int i=1;i<101;i++){
                        if (bulbs_arr[i]){
                                ans.add(i);
                        }
                }
                return ans;

        }
}
