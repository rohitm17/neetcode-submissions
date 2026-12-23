class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> st = new Stack<>();
        
        int L = temperatures.length;
        int[] res = new int[L];
        st.push(0);
        for(int i=1;i<L;i++){
           while(st.size()>0 && temperatures[st.peek()]<temperatures[i]){
            int index = st.pop();
            res[index]=i-index;
           }
            st.push(i);
        }
        return res;
    }
}
