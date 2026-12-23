class Solution {
    public int evalRPN(String[] tokens) {
       
        int num1=0,num2=0;
        Stack<Integer> st = new Stack<>();
        Set<String> set = new HashSet<>();
        set.add("*");
        set.add("/");
        set.add("-");
        set.add("+");

        for(String str : tokens){
           
            if (!set.contains(str)) {
                st.push(Integer.parseInt(str));
            }   
            else{

                if(st.size()>=2){
                    
                    num2 =st.pop();
                    num1 = st.pop();
                    switch (str){
                        case "+" :
                            st.push(num1+num2);
                            break;
                        case "-":
                            st.push(num1-num2);
                            break;
                        case "*":
                            st.push(num1*num2); 
                            break;
                        case "/":
                            st.push(num1/num2);
                            break;           
                    }
                }

            }
        }
        return st.pop();


    }
}
