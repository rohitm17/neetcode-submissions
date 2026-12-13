class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase().trim();
        List<Character> chs = new ArrayList<>();
        char[] ch = s.toCharArray();
        int l = ch.length;
        for(int i=0;i<l;i++){
            if((ch[i]>='a' && ch[i]<='z')||(ch[i]>='0' && ch[i]<='9')){
                chs.add(ch[i]);
            }
        }

        StringBuilder sb = new StringBuilder(chs.size());
        for (Character c : chs) 
            sb.append(c);
       

        String original = sb.toString();   // save before reversing
        sb.reverse();

       return original.equals(sb.toString());  


    }
}
