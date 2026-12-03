class Solution {
    public List<String> letterCombinations(String digits) {
        char[][] arr = {{}, {}, {'a','b','c'}, {'d','e','f'}, {'g','h','i'}, {'j','k','l'}, {'m','n','o'}, {'p','q','r','s'}, {'t','u','v'}, {'w','x','y','z'}};
        ArrayList<char[]> res = new ArrayList<>();
        ArrayList<String> res2 = new ArrayList<>();
        int len = digits.length();
        int[] pos = new int[len];
        for (int i=0;i<len;i++){
            pos[i] = digits.charAt(i) - '0';
        }
        int[] looping = new int[len];
        int[] repeating = new int[len];
        int temp = 1;
        looping[len-1] = 1;
        for (int i=len-2;i>=0;i--){
            looping[i] = ((arr[pos[i+1]]).length)*temp;
            temp = looping[i];
        }
        temp = 1;
        repeating[0] = 1;
        for (int i=1;i<len;i++){
            repeating[i] = ((arr[pos[i-1]]).length)*temp;
            temp = repeating[i];
        }
        int ul = looping[0];
        for (char ch:arr[pos[0]]){
            for (int k=0;k<ul;k++){
                char[] interm = new char[len];
                interm[0] = ch;
                res.add(interm); 
            }
        }
        if (len==1){
            for (char[] arr2:res){
                res2.add(new String(arr2));           
            }
            return res2;
        }
        
        for (int i=1;i<len;i++){
            int w = 0;
            ul = looping[i];
            int ul0 = repeating[i];
            for (int j=0;j<ul0;j++){
                for (char ch:arr[pos[i]]){
                    for (int k=0;k<ul;k++){
                        res.get(w)[i] = ch;
                        if (i==len-1){
                            res2.add(new String(res.get(w)));
                        }
                        w++;
                    }
                }
            }
        }

        

        return res2;

        
    }
}
