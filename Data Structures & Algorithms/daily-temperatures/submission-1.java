class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> st=new Stack<>();
        int[] ans=new int[temperatures.length];
        for(int i=0;i<temperatures.length;i++){
            if(st.isEmpty() || temperatures[st.peek()]>=temperatures[i]){
                st.push(i);
            }
            else{
                while(!st.isEmpty() && temperatures[st.peek()]<temperatures[i]){
                    int last=st.pop();
                    ans[last]=i-last;
                }
                st.push(i);
            }
        }
        return ans;
    }
}
