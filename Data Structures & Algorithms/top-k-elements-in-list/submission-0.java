class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;
        Map<Integer,Integer> m = new HashMap<>();
        for(int i:nums){
            m.put(i,m.getOrDefault(i,0)+1); //frequencies
        }


        Map<Integer, Integer> sorted = m.entrySet().stream()
    .sorted(Map.Entry.<Integer, Integer>comparingByValue(Comparator.reverseOrder()))
    .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,
                              (a, b) -> a, LinkedHashMap::new));  

                              int[] ans = new int[k];
int idx = 0;
for (int val : sorted.keySet()) {
    ans[idx++] = val;
    if(idx==k){
        break;
    }
}   

return ans;
    }
}
