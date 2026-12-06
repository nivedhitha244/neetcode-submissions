class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<tokens.length;i++){
            String val=tokens[i];
            switch(val){
                case "+":
                    st.push(st.pop() + st.pop());
                    break;
                case "-":
                    int right=st.pop();
                    int left=st.pop();
                    st.push(left-right);
                    break;
                case "*":
                    st.push(st.pop()*st.pop());
                    break;
                case "/":
                    int down=st.pop();
                    int up=st.pop();
                    st.push(up/down);
                    break;
                default:
                    st.push(Integer.parseInt(val));

            }
        
        }
        return st.pop();
    }
}
