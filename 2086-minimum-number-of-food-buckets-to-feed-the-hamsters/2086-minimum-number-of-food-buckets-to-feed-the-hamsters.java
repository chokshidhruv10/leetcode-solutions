class Solution {
    public int minimumBuckets(String hamsters) {
        int count=0;
        boolean[] used=new boolean[hamsters.length()];
        for(int i=0;i<hamsters.length();i++){
            char ch=hamsters.charAt(i);
            if(ch=='H' && i>0 && used[i-1]){
                continue;
            }
            else if((i==0 && ch=='H') && i+1<hamsters.length() && hamsters.charAt(i+1)=='.'){
                count++;
                used[i+1]=true;
            }else if((i==hamsters.length()-1 && ch=='H') && i-1>=0 && hamsters.charAt(i-1)=='.'){
                count++;
                used[i-1]=true;
            }else if((ch=='H' && i+1<hamsters.length() && hamsters.charAt(i+1)=='.')){
                count++;
                used[i+1]=true;
            }
            else if(ch=='H' && i>0 && hamsters.charAt(i-1)=='.'){
                count++;
                used[i-1]=true;
            }
            else if(ch=='H'){
                return -1;
            }
        }
        return count;
    }
}