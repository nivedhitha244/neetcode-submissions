class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        int[][] q=new int[queries.length][2];
        for(int i=0;i<q.length;i++){
            q[i][0]=queries[i];
            q[i][1]=i;
        }
        Arrays.sort(q,(a,b)->Integer.compare(a[0],b[0]));
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->Integer.compare(a[0],b[0]));
        int[] ans=new int[queries.length];
        int j=0;
        for(int i=0;i<q.length;i++){
            int query=q[i][0];
            int index=q[i][1];
            while(j<intervals.length && intervals[j][0]<=query){
                int len=(intervals[j][1]-intervals[j][0])+1;
                pq.add(new int[]{len,intervals[j][1]});
                j++;
            }
            while(!pq.isEmpty() && pq.peek()[1]<query){
                pq.poll();
            }
            if(pq.isEmpty()){
                ans[index]=-1;
            }
            else{
                ans[index]=pq.peek()[0];
            }
        }
        return ans;
    }
}
