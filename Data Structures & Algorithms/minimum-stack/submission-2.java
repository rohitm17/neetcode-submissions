class MinStack {

    /** initialize your data structure here. */
    public class Pairs{
        int val;
        int min=1000;
        Pairs(int val,int min){
            this.val=val;
            this.min=min;
        }
    }
    Stack<Pairs> st;
    public MinStack() {
        st= new Stack<Pairs>();
    }
    
    public void push(int val) {
        if(st.isEmpty()){
            st.add(new Pairs(val,val));
        }
        else{
            
            st.add(new Pairs(val,Math.min(val,st.peek().min)));
        }
    }
    
    public void pop() {
        st.pop();
    }
    
    public int top() {
       return st.peek().val;
    }
    
    public int getMin() {
        
        return st.peek().min;
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(val);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */