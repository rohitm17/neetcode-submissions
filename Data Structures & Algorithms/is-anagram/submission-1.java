class Solution {
    public boolean isAnagram(String s, String t) {
          if (s.length() != t.length()) {
            return false;
        }

        Map<Character,Integer> m1 = new HashMap<>();
        Map<Character,Integer> m2 = new HashMap<>();
        char[] c1 = s.toCharArray();
        char[] c2 = t.toCharArray();
        for(char c:c1){
            m1.put(c, m1.getOrDefault(c, 0) + 1);
        }
        for(char c:c2){
           m2.merge(c, 1, Integer::sum);
           //same as  m2.put(c, m1.getOrDefault(c, 0) + 1);
        }
        if(m1.size()!=m2.size()){
            return false;
        }
        for(Map.Entry<Character,Integer> e : m1.entrySet()){

            if(!Objects.equals(m2.get(e.getKey()), e.getValue())){
                return false;
            }
        }
        return true;
    }
}
