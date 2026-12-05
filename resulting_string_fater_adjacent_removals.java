// Solution 1
class Solution {
    public String resultingString(String s) {
        int l0 = 0;
        int l1 = 1;
        int siz = s.length();
        int r0 = siz - 1;
        StringBuilder sb = new StringBuilder(s);
        boolean is_pres = true;
        boolean lr = false, rr = false;
        while ((siz = sb.length())>=2){
            if (!is_pres){
                break;
            }
            is_pres = false;
            if (siz==2){
                if (is_adj(sb, 0, 1)){
                    return "";
                }
            }
            l0 = 0;
            l1 = 1;
            r0 = siz - 1;
            while (l0<r0){
                lr = is_adj(sb, l0, l1);
                if (lr){
                    sb.deleteCharAt(l1);
                    sb.deleteCharAt(l0);
                    is_pres = true;
                    r0-=2;
                    if (l0>0){
                        l0--;
                        l1--;
                    }
                } else {
                    l0++;
                    l1++;
                }
            }

        }
        return sb.toString();
    }

    boolean is_adj(StringBuilder sb, int l0, int l1){
        if (Math.abs(sb.charAt(l0)-sb.charAt(l1))==1 || Math.abs(sb.charAt(l0)-sb.charAt(l1))==25){
            return true;
        }
        return false;
    }
}

// Solution 2
class Solution {
    public String resultingString(String s) {
        char[] result = new char[s.length()];
        int top = -1;
        for (char c:s.toCharArray()){
            if (top>=0 && is_adj(c, result[top])){
                top--;
            } else {
                top++;
                result[top] = c;
            }
        }
        return new String(result, 0, top+1);
    }

    boolean is_adj(char c1, char c2){
        if (Math.abs(c1-c2)==1 || Math.abs(c1-c2)==25){
            return true;
        }
        return false;
    }
}
