class Solution {
    public int firstMatchingIndex(String s) {
        int min=Integer.MAX_VALUE;
        char[] arr=s.toCharArray();
        for(int i=0;i<arr.length;i++){
            if(arr[i]==arr[arr.length-i-1]){
                min=Math.min(min,i);
            }
        }
        if(min==Integer.MAX_VALUE){
            return -1;
        }
        return min;
    }
}