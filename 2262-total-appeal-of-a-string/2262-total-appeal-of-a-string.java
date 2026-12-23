class Solution {
    public long appealSum(String s) {
        int[] arr = new int[26];
        Arrays.fill(arr,-1);
        long ans = 0;
        int sum = 0;
        for(int i = 0;i<s.length();i++){
            int ch = s.charAt(i)-'a';
            sum += i- arr[ch];
            ans+=sum;
            arr[ch]=i;
        }
        return ans;
    }
}  
//run kar