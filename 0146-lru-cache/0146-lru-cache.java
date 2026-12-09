import java.util.LinkedHashMap;

class LRUCache {

    private LinkedHashMap<Integer, Integer> cache;
    private int capacity;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        cache = new LinkedHashMap<>(capacity, 0.75f, true);
    }

    public int get(int key) {
        if (!cache.containsKey(key)) {
            return -1;
        }

        return cache.get(key);
    }

    public void put(int key, int value) {
        cache.put(key, value);

        if (cache.size() > capacity) {
            int leastUsed = cache.keySet().iterator().next();
            cache.remove(leastUsed);
        }
    }
}



        
    
    

        

    

        
    


/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */