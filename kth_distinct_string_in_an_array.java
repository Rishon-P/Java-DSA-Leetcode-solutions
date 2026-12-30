class Solution {
    public String kthDistinct(String[] arr, int k) {
                int[][][][][] alphabets = new int[26][27][27][27][27];
                int rank = 1;
                int i1, i2, i3, i4, i5 ;
                for (String letter:arr){
                        int len = letter.length();
                        if (len==5){
                                i1 = letter.charAt(0) - 'a';
                                i2 = letter.charAt(1) - 'a';
                                i3 = letter.charAt(2) - 'a';
                                i4 = letter.charAt(3) - 'a';
                                i5 = letter.charAt(4) - 'a';
                        } else if (len==4){
                                i1 = letter.charAt(0) - 'a';
                                i2 = letter.charAt(1) - 'a';
                                i3 = letter.charAt(2) - 'a';
                                i4 = letter.charAt(3) - 'a';
                                i5 = 26;
                        } else if (len==3){
                                i1 = letter.charAt(0) - 'a';
                                i2 = letter.charAt(1) - 'a';
                                i3 = letter.charAt(2) - 'a';
                                i4 = 26;
                                i5 = 26;
                        } else if (len==2){
                                i1 = letter.charAt(0) - 'a';
                                i2 = letter.charAt(1) - 'a';
                                i3 = 26;
                                i4 = 26;
                                i5 = 26;
                        } else {
                                i1 = letter.charAt(0) - 'a';
                                i2 = 26;
                                i3 = 26;
                                i4 = 26;
                                i5 = 26;
                        }
                        alphabets[i1][i2][i3][i4][i5]++;
                }
                for (String letter:arr){
                        int len = letter.length();
                        if (len==5){
                                i1 = letter.charAt(0) - 'a';
                                i2 = letter.charAt(1) - 'a';
                                i3 = letter.charAt(2) - 'a';
                                i4 = letter.charAt(3) - 'a';
                                i5 = letter.charAt(4) - 'a';
                        } else if (len==4){
                                i1 = letter.charAt(0) - 'a';
                                i2 = letter.charAt(1) - 'a';
                                i3 = letter.charAt(2) - 'a';
                                i4 = letter.charAt(3) - 'a';
                                i5 = 26;
                        } else if (len==3){
                                i1 = letter.charAt(0) - 'a';
                                i2 = letter.charAt(1) - 'a';
                                i3 = letter.charAt(2) - 'a';
                                i4 = 26;
                                i5 = 26;
                        } else if (len==2){
                                i1 = letter.charAt(0) - 'a';
                                i2 = letter.charAt(1) - 'a';
                                i3 = 26;
                                i4 = 26;
                                i5 = 26;
                        } else {
                                i1 = letter.charAt(0) - 'a';
                                i2 = 26;
                                i3 = 26;
                                i4 = 26;
                                i5 = 26;
                        }
                        if (alphabets[i1][i2][i3][i4][i5]==1){
                                if (rank==k){
                                        return letter;
                                }
                                rank++;
                        }
                }
                return "";
        }


}
