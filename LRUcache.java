class LRUCache {

    int capacity = -1;
    ArrayList<Integer> keys = new ArrayList<>();
    HashMap<Integer, Integer> maps = new HashMap<>();

    public LRUCache(int capacity){
            this.capacity = capacity;
    }

    public int get(int key){
            if (maps.containsKey(key)){
                    keys.remove(Integer.valueOf(key));
                    keys.add(key);
            }
            return maps.getOrDefault(key, -1);
    }

    public void put(int key, int value){
            if (keys.contains(key)){
                    keys.remove(Integer.valueOf(key));
                    keys.add(key);
                    maps.put(key, value);
            } else {
                    if (keys.size()==capacity){
                            maps.remove(keys.get(0));
                            keys.remove(0);
                    }
                    keys.add(key);
                    maps.put(key, value);
            }
    }

}

