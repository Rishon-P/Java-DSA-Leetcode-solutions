class Solution {
    public int[] exclusiveTime(int n, List<String> logs) { 
                int[] ans = new int[n]; 
                Stack<Integer> stacked = new Stack<>();
                int logs_len = logs.size();
                int max_time = Integer.valueOf(logs.get(logs_len-1).split(":")[2]);
                int id = -1, timestamp = -1;
                String action = "";
                int prev_id = -1, prev_timestamp = -1;
                String prev_action = "";
                int next = 0;
                String[] parts = logs.get(next).split(":");
                id = Integer.valueOf(parts[0]);
                action = parts[1];
                timestamp = Integer.valueOf(parts[2]);
                for (int i=0; i<logs_len; i++){
                        if (i==0){ 
                                parts = logs.get(i).split(":");
                                prev_id = Integer.valueOf(parts[0]);
                                prev_timestamp = Integer.valueOf(parts[2]);
                                prev_action = parts[1];
                                stacked.push(prev_id);
                                continue;
                        }
                        parts = logs.get(i).split(":");
                        id = Integer.valueOf(parts[0]);
                        timestamp = Integer.valueOf(parts[2]);
                        action = parts[1];
                        if (id==prev_id){
                                if (prev_action.equals(action)){
                                        ans[id] += timestamp - prev_timestamp;
                                        if (prev_action.equals("end")){
                                                if (!stacked.isEmpty()){
                                                        stacked.pop();
                                                }
                                        } else {
                                                stacked.push(id);
                                        }
                                } else {
                                        if (prev_action.equals("start")){
                                                ans[id] += timestamp - prev_timestamp + 1;
                                                if (!stacked.isEmpty()){
                                                        stacked.pop();
                                                }
                                        } else {
                                                if (!stacked.isEmpty()){
                                                        ans[stacked.peek()] += timestamp - prev_timestamp - 1;
                                                        stacked.push(id);
                                                }
                                        }
                                }
                        }  else {  
                                if (prev_action.equals(action)){
                                        if (action.equals("start")){
                                                ans[prev_id] += timestamp - prev_timestamp;
                                                stacked.push(id);
                                        } else {
                                                ans[id] += timestamp - prev_timestamp;
                                                stacked.pop();
                                        }
                                } else {
                                        if (prev_action.equals("end")){
                                                if (!stacked.isEmpty()){
                                                        ans[stacked.peek()] += timestamp - prev_timestamp - 1;
                                                }
                                                stacked.push(id);
                                        }
                                }
                        }
                        prev_id = id;
                        prev_action = action; 
                        prev_timestamp = timestamp;
                        
                }
                return ans;
        }

}
