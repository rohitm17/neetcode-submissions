class Solution {
    public int lengthOfLongestSubstring(String s) {
        int L = s.length();

        int j=1,max = 0;
        for(int i=0;i<L;i++){
            char ch = s.charAt(i);
            j=i+1;
            Map<Character,Integer> picked = new HashMap<>();
            picked.put(ch,i);
            while(j<L  && !picked.containsKey(s.charAt(j))){
                picked.put(s.charAt(j),j);
                j++;
            }
            max = Math.max(max,picked.size());
            i=j<L?picked.get(s.charAt(j)):j-1;
        }
        return max;
    }
}
