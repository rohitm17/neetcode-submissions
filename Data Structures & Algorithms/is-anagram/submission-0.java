class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character,Integer> m1 = new HashMap<>();
        Map<Character,Integer> m2 = new HashMap<>();
        char[] c1 = s.toCharArray();
        char[] c2 = t.toCharArray();
        for(char c:c1){
            if(m1.containsKey(c)){
                int v = m1.get(c);
                m1.put(c,v+1);
            }else{
                m1.put(c,1);
            }
        }
        for(char c:c2){
            if(m2.containsKey(c)){
                int v = m2.get(c);
                m2.put(c,v+1);
            }else{
                m2.put(c,1);
            }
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
