class Solution {
    public int largestRectangleArea(int[] heights) {
       Stack<Integer> st=new Stack<>();
       int maxArea=0;
       int n=heights.length;
       for(int i=0;i<n;i++){
        while(!st.isEmpty() && heights[i]<heights[st.peek()]){
           int element=st.peek();
           st.pop();
           int pse=st.isEmpty()?-1:st.peek();
           int nse=i;
           maxArea=Math.max(maxArea,heights[element]*(nse-pse-1));
        }
        st.push(i);
       }
        while(!st.isEmpty()){
            int element=st.peek();
           st.pop();
           int pse=st.isEmpty()?-1:st.peek();
           int nse=n;
           maxArea=Math.max(maxArea,heights[element]*(nse-pse-1));
        }
        return maxArea;
    }
}
