class Solution {
    public String intToRoman(int num) {
        StringBuilder ans = new StringBuilder();
        int q;

        if (num>=1000){
            q = num/1000;
            for (int i=0;i<q;i++){
                ans.append("M");
            }
        }
        num = num%1000;

        if (num>=100 && num<=999){
            compute(ans, num/100, "C", "D", "M");
            num = num%100;
        }

        if (num>=10 && num<=99){
            compute(ans, num/10, "X", "L", "C");
            num = num%10;
        }

        if (num>=1 && num<=9){
            compute(ans, num, "I", "V", "X");
        }

        return ans.toString();
        
        

    }

    void compute(StringBuilder ans, int num, String pre, String mid, String post){
        int q;
        if (num>=1 && num<=9){
            q = num;
            if (q>=1 && q<=3){
                for (int i=0;i<q;i++){
                    ans.append(pre);
                }
            } else if (q==4){
                ans.append(pre);
                ans.append(mid);
            } else if (q>=5 && q<=8){
                ans.append(mid);
                for (int i=0;i<q-5;i++){
                    ans.append(pre);
                }
            } else {
                ans.append(pre);
                ans.append(post);
            }
        }
    }
}