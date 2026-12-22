class Solution {
    public int evalRPN(String[] tokens) {
                ArrayList<String> buffer = new ArrayList<>();
                int ind = -1;
                int left, right;
                for (String token:tokens){
                        switch (token) {
                                case "+":
                                        right = Integer.valueOf(buffer.remove(ind--));
                                        left = Integer.valueOf(buffer.remove(ind--));
                                        int sum = left+right;
                                        buffer.add(String.valueOf(sum));
                                        ind++;
                                        break;
                                case "-":
                                        right = Integer.valueOf(buffer.remove(ind--));
                                        left = Integer.valueOf(buffer.remove(ind--));
                                        int dif = left-right;
                                        buffer.add(String.valueOf(dif));
                                        ind++;
                                        break;
                                case "*":
                                        right = Integer.valueOf(buffer.remove(ind--));
                                        left = Integer.valueOf(buffer.remove(ind--));
                                        int prod = left*right;
                                        buffer.add(String.valueOf(prod));
                                        ind++;
                                        break;
                                case "/":
                                        right = Integer.valueOf(buffer.remove(ind--));
                                        left = Integer.valueOf(buffer.remove(ind--));
                                        int quot = left/right;
                                        buffer.add(String.valueOf(quot));
                                        ind++;
                                        break;
                                default:
                                        buffer.add(token);
                                        ind++;
                        }
                }
                return Integer.valueOf(buffer.get(0));
        }

}
