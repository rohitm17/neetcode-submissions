class Solution {
    public boolean isValid(String s) {
        int l = s.length();
        if(l<2){
            return false;
        }

        Map<Character,Character> m = new HashMap<>();
        m.put(')','(');
        m.put(']','[');
        m.put('}','{');
       
        Stack<Character> st = new Stack<>();

        for(int i=0;i<l;i++){
            char c = s.charAt(i);
            if(c==')' || c=='}' || c==']'){
                if(st.size()>0  && m.get(c)==st.peek()){
                    st.pop();
                }else{
                    return false;
                }
            }else{
                st.push(c);
            }
        }
        if(st.size()!=0){
            return false;
        }
        return true;
    }
}
