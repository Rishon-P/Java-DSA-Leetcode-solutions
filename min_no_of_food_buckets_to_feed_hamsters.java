class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int i = 0;
        int no_b = 0;
        int h = 0;
        boolean[] visited = new boolean[n];
        ArrayList<Integer>[] feeder = new ArrayList[n];
        HashSet<Integer> ham_ind = new HashSet<>();
        int no_h = 0;
        ArrayList<Integer> emp_ind = new ArrayList<>();
        
        for (char ch:hamsters.toCharArray()){
            if (ch=='H'){
                ham_ind.add(i);
                no_h++;
            }
            if (ch=='.'){
                emp_ind.add(i);
                feeder[i] = new ArrayList<>();
                if (i>0 && hamsters.charAt(i-1)=='H'){
                    feeder[i].add(i-1);
                }
                if (i<n-1 && hamsters.charAt(i+1)=='H'){
                    feeder[i].add(i+1);
                }
            }
            i++;
        }
        int no_emp = emp_ind.size();
        if (no_emp==0){
            return -1;
        }
        for (i=0;i<no_emp-1;i++){
            int ind = emp_ind.get(i);
            int n_ind = emp_ind.get(i+1);
            if (feeder[ind].isEmpty() || ((ind>0 && feeder[ind].size()==1) && visited[n_ind])){
                continue;
            }
            int l1 = feeder[ind].size(), l2 = feeder[n_ind].size();
            if (l1==2 && l2==2){
                if (!visited[feeder[ind].get(0)]){
                    visited[feeder[ind].get(0)] = true;
                    visited[feeder[ind].get(1)] = true;
                    no_b++;
                    h += 2;
                } else {
                    if (feeder[ind].get(1).equals(feeder[n_ind].get(0))){
                        continue;
                    } else {
                        visited[feeder[ind].get(1)] = true;
                        h++;
                        no_b++;
                    }
                }
            } else if (l1==2){
                h++;
                if (!visited[feeder[ind].get(0)]){
                    h++;
                }
                visited[feeder[ind].get(0)] = true;
                visited[feeder[ind].get(1)] = true;
                no_b++;
            } else if (l2==2){
                if (feeder[ind].get(0).equals(feeder[n_ind].get(0))){
                    continue;
                } else {
                    visited[feeder[ind].get(0)] = true;
                    h++;
                    no_b++;
                }
            } else {
                if (visited[feeder[ind].get(0)]){
                    continue;
                }
                visited[feeder[ind].get(0)] = true;
                h++;
                no_b++;
            }
        }
        int no = feeder[emp_ind.get(no_emp-1)].size();
        int ind1, ind2;
        if (no==2){
            ind1 = feeder[emp_ind.get(no_emp-1)].get(0);
            ind2 = feeder[emp_ind.get(no_emp-1)].get(1);
            if (!visited[ind1] || !visited[ind2]){
                if (!visited[ind1]){
                    h++;
                }
                if (!visited[ind2]){
                    h++;
                }
                no_b++;
            } 
        } else if (no==1){
            if (!visited[feeder[emp_ind.get(no_emp-1)].get(0)]){
                no_b++;
                h++;
            }
        }
        if (h==no_h){
            return no_b;
        } else {
            return -1;
        }
    }
}
