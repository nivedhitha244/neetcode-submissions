class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        ArrayList<int[]> arr= new ArrayList<>();
        for(int i=0;i<intervals.length;i++){
            if(arr.size()==0 || arr.get(arr.size()-1)[1]<intervals[i][0]){
                arr.add(intervals[i]);
            }
            else{
                arr.get(arr.size()-1)[1]=Math.max(arr.get(arr.size()-1)[1],intervals[i][1]);
            }
        }
        return arr.toArray(new int[arr.size()][]);
    }
}
