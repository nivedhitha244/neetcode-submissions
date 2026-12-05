class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] arr=new int[temperatures.length];
        for(int i=0;i<temperatures.length;i++){
            int max=temperatures[i];
            int cnt=-1;
            for(int j=i;j<temperatures.length;j++){
                cnt++;
                if(max<temperatures[j]){
                    break;
                }
                if(j==temperatures.length-1){
                    cnt=0;
                }
            }
            arr[i]=cnt;
        }
        return arr;
    }
}
