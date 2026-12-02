class Solution {
	public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
		int len = s.length();
		int len2 = pairs.size();
		boolean[] visited = new boolean[len];
		ArrayList<Integer>[] adj_list = new ArrayList[len];
		int e1, e2;
		StringBuilder sb = new StringBuilder(s);
		for (int i=0;i<len;i++){
            		adj_list[i] = new ArrayList<>();
        	}
		for (int i=0;i<len2;i++){
			e1 = pairs.get(i).get(0);
			e2 = pairs.get(i).get(1);
			adj_list[e1].add(e2);
			adj_list[e2].add(e1);
		}
		for (int i=0;i<len;i++){
			if (!visited[i]){
				ArrayList<Integer> indices = new ArrayList<>();
				ArrayList<Character> chars = new ArrayList<>();
				indices.add(i);	
				chars.add(sb.charAt(i));
				visited[i] = true;
				DFS(adj_list, i, len, sb, visited, indices, chars);
				Collections.sort(indices);
				Collections.sort(chars);
				int siz = indices.size();
				for (int k=0;k<siz;k++){
					sb.setCharAt(indices.get(k),chars.get(k)); 
				}
			}
		}
		return sb.toString();
    	}

	void DFS(ArrayList<Integer>[] adj_list, int j, int len, StringBuilder sb, boolean[] visited, ArrayList<Integer> indices, ArrayList<Character> chars){
		for (int i:adj_list[j]){
			if (!visited[i]){
				if (adj_list[j].contains(i)){
					indices.add(i);
					chars.add(sb.charAt(i));
					visited[i] = true;
					DFS(adj_list, i, len, sb, visited, indices, chars);
				}	
			}
		}
	}
}