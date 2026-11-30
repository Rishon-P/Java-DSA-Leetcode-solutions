class Solution {
	public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
		HashSet<Integer>[] restrictions_u = new HashSet[n];
		int[] rank = new int[n];
		int[] parent = new int[n];
		int siz = restrictions.length;
		int siz2 = requests.length;
		boolean[] result = new boolean[siz2];
		for (int i=0;i<n;i++){
			restrictions_u[i] = new HashSet<>();
            parent[i] = i;
		}
		int e1, e2;
		for (int i=0;i<siz;i++){
			e1 = restrictions[i][0];
			e2 = restrictions[i][1];
			restrictions_u[e1].add(e2);
			restrictions_u[e2].add(e1);
		}
		for (int i=0;i<siz2;i++){
			result[i] = union(parent, rank, restrictions_u, requests[i][0], requests[i][1]);
		}

		return result;
		
	}

	int find(int n1, int[] parent){
		if (parent[n1]!=n1){
			return find(parent[n1], parent);
		}
		return n1;
	}	

	boolean union(int[] parent, int[] rank, HashSet<Integer>[] restrictions_u, int x, int y){
		int rootx = find(x, parent);
		int rooty = find(y, parent);

		if (restrictions_u[rootx].contains(rooty) || restrictions_u[rooty].contains(rootx)){
			return false;
		}

        int absorbed, newr;

		if (rank[rootx]>rank[rooty]){
			parent[rooty] = rootx;
			restrictions_u[rootx].addAll(restrictions_u[rooty]);
            absorbed = rooty;
			newr = rootx;
		} else if (rank[rooty]>rank[rootx]){
			parent[rootx] = rooty;
			restrictions_u[rooty].addAll(restrictions_u[rootx]);
            absorbed = rootx;
			newr = rooty;
		} else {
			parent[rooty] = rootx;
			restrictions_u[rootx].addAll(restrictions_u[rooty]);
			rank[rootx]++;
            absorbed = rooty;
			newr = rootx;
		}

        for (int enem_root:restrictions_u[absorbed]){
            restrictions_u[enem_root].add(newr);
        }
		return true;
	}
	
		
}