class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        ArrayList<int[]> arr=new ArrayList<>();
        for(int i=0;i<intervals.length;i++){
            arr.add(intervals[i]);
        }
        arr.add(newInterval);
        arr.sort((a,b)->Integer.compare(a[0],b[0]));
        ArrayList<int[]> fin=new ArrayList<>();
        for(int i=0;i<arr.size();i++){
            if(fin.size()==0 || fin.get(fin.size()-1)[1]<arr.get(i)[0]){
                fin.add(arr.get(i));
            }
            else{
                fin.get(fin.size()-1)[1]=Math.max( fin.get(fin.size()-1)[1],arr.get(i)[1]);
            }
        }
        return fin.toArray(new int[fin.size()][]);
    }
}
