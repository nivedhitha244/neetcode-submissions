class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        int[] out=new int[queries.length];
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        int[] intcnt=new int[intervals.length];
        for(int i=0;i<intervals.length;i++){
            intcnt[i]=(intervals[i][1]-intervals[i][0])+1;
        }
        for(int i=0;i<queries.length;i++){
            int min=Integer.MAX_VALUE;
            for(int j=0;j<intervals.length;j++){
                if(intervals[j][0]<=queries[i] && queries[i]<=intervals[j][1]){
                    min=Math.min(min,intcnt[j]);
                }
            }
            out[i]=min==Integer.MAX_VALUE?-1:min;
        }
        return out;
    }
}
