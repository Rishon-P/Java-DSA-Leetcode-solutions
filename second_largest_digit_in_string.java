class Solution {
    public int secondHighest(String s) {
                int highest = -1;
                int second_highest = -1;
                for (char ch:s.toCharArray()){
                        if (Character.isDigit(ch)){
                                if (highest==-1){ 
                                        highest = ch-'0';
                                } else {
                                        int num = ch-'0';
                                        if (num>highest){
                                                second_highest = highest;
                                                highest = num;
                                        } else if (num!=highest) {
                                                second_highest = Math.max(second_highest, num);
                                        }
                                }
                        }
                } 
                return second_highest;
        }

}
