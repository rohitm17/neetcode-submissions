class TimeMap {

    class Pair{
        int timestamp;
        String value;
        Pair(int t, String v){
            this.timestamp = t;
            this.value =v;
        }
    }

    Map<String,List<Pair>> m ;
    public TimeMap() {
        m = new HashMap<String,List<Pair>>();
        
    }
    
    public void set(String key, String value, int timestamp) {
      m.computeIfAbsent(key, k -> new ArrayList<>()).add(new Pair(timestamp, value));
    }
    
   public String get(String key, int timestamp) {
    List<Pair> l = m.get(key);
    if (l == null) return "";

    int low = 0, high = l.size() - 1;
    String res = "";
    while (low <= high) {
        int mid = low + (high - low) / 2;
        if (l.get(mid).timestamp <= timestamp) {
            res = l.get(mid).value;   // candidate answer
            low = mid + 1;            // aur bada dhundo
        } else {
            high = mid - 1;
        }
    }
    return res;
    }
}
