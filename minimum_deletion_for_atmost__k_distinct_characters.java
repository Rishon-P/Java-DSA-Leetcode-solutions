class Solution {
    public int minDeletion(String s, int k) {
                int distinct = 0;
                int[] alphabets = new int[26];
                int to_remove = 0;
                TreeMap<Integer, ArrayList<Character>> mapped = new TreeMap<>();
                for (char ch:s.toCharArray()){
                        int ascii = (int) ch-'a';
                        if (alphabets[ascii]==0){
                                distinct++;
                        }
                        alphabets[ascii]++;
                }
                if (distinct<=k){
                        return 0;
                }
                int count;
                for (int i=0;i<26;i++){
                        count = alphabets[i];
                        if (count==0){
                                continue;
                        }
                        if (!mapped.containsKey(count)){
                                mapped.put(count, new ArrayList<>());
                        }
                        char ch = (char) (97+i);
                        mapped.get(count).add(ch);
                }
                int char_to_be_removed = distinct - k;
                for (int key:mapped.keySet()){
                        int siz = mapped.get(key).size();
                        if (siz>=char_to_be_removed){
                                to_remove += key*char_to_be_removed;
                                return to_remove;
                        } else {
                                to_remove += key*siz;
                                char_to_be_removed -= siz;
                        }
                        if (char_to_be_removed==0){
                                return to_remove;
                        }
                }
                return to_remove;
        }

}
