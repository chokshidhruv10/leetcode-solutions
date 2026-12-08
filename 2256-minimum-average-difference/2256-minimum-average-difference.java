class Solution {
    public int minimumAverageDifference(int[] nums) {
        long[] arr=new long[nums.length];
        long sum=0;
        for(int i=0;i<nums.length;i++){
            sum += nums[i];
            arr[i]=sum;
        }
        long ans=Long.MAX_VALUE;
        int n=arr.length;
        int count=0;
        for(int i = 0; i<n; i++){
            long val= Math.abs(arr[i]/(i+1) - (i==n-1?0:(arr[n-1] - arr[i])/(n-i-1)));
            if(val<ans){
                ans = val;
                count = i;
            }
        }
        return count;
    }
}