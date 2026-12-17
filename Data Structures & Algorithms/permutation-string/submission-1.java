class Solution {
    public boolean checkInclusion(String s1, String s2) {

        int l1 = s1.length(), l2 = s2.length();
        if(l1>l2){
            return false;
        }
        char[] ch = s1.toCharArray();
        Arrays.sort(ch);
        String str = String.valueOf(ch);
        for(int i=0;i<=l2-l1;i++){
            String sub = s2.substring(i,i+l1);
            char[] ch1 = sub.toCharArray();
            Arrays.sort(ch1);
            String str2 = String.valueOf(ch1);
            if(str2.equals(str)){
                return true;
            }
        }
        return false;
        
    }
}
