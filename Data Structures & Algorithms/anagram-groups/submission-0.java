class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        int L = strs.length;
        Map<String,List<String>> m = new HashMap<>();
        for(int i=0;i<L;i++){
            char[] c = strs[i].toCharArray();
            Arrays.sort(c);
            String s = String.valueOf(c);
            // computeIfAbsent creates the list only if the key is missing
m.computeIfAbsent(s, k -> new ArrayList<>()).add(strs[i]);   
        }
        List<List<String>> ans = new ArrayList<>(m.values());
        return ans;
        
    }
}