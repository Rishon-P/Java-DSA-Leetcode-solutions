class Solution {
        public boolean matchReplacement(String s, String sub, char[][] mappings) {
                boolean[][] original = new boolean[128][128];
                int n = sub.length();
                for (char[] ch:mappings){
                        int ascii = (int) ch[0];
                        int ascii2 = (int) ch[1];
                        original[ascii][ascii2] = true;;
                }
                String sub_mod = "";
                boolean found = true;
                for (int k=0;k<=s.length()-n;k++){
                        sub_mod = s.substring(k, k+n);
                        found = true;
                        for (int i=0;i<n;i++){
                                if (sub_mod.charAt(i)!=sub.charAt(i)){
                                        if (!original[(int)sub.charAt(i)][(int)sub_mod.charAt(i)]){
                                                found = false;
                                                break;
                                        }      
                                }
                        }
                        if (found){
                                return true;
                        }
                }
                return false;
        }

}
