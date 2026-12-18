class MinStack {
    List<Integer> l ;
    public MinStack() {
        l = new ArrayList<Integer>();
    }
    
    public void push(int val) {
        l.add(val);
    }
    
    public void pop() {
        l.remove(l.size()-1);
    }
    
    public int top() {
       return  l.get(l.size()-1);
    }
    
    public int getMin() {
        int min = Integer.MAX_VALUE;
        for(int i=0;i<l.size();i++){
            min = Math.min(min, l.get(i));
        }
        return min;
    }
}
