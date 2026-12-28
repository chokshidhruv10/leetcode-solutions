class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int j = 0;
        boolean[] ans = new boolean[n];
        for(int i = 0;i<n;i++){
            if(lights[i]>0){
                j= Math.max(j-1,lights[i]);
           

                ans[i]=true;
            }
            else if(j>0){
                ans[i]=true;
                j--;
            }
        }
        j=0;
        for(int i = n-1;i>=0;i--){
            if(lights[i]>0){
                j= Math.max(j-1,lights[i]);
                ans[i]=true;
            }
            else if(j>0){
                ans[i]=true;
                j--;
            }
        }
        int len = 0;
        int count = 0;
        for(int i =0;i<n;i++){
            if(ans[i]){
                
                count+= (len+2)/3;
                len=0;
            }
            else{
             len++;
            }
        }
        count+=(len+2)/3;
        return count;
    }
}