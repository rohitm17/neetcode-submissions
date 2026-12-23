class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<int[]> st = new Stack<>();
        
        int L = temperatures.length;
        int[] res = new int[L];
        st.push(new int[]{temperatures[0],0});
        for(int i=1;i<L;i++){
           while(st.size()>0 && st.peek()[0]<temperatures[i]){
            int index = st.pop()[1];
            res[index]=i-index;
           }
            st.push(new int[]{temperatures[i],i});
        }
        return res;
    }
}
