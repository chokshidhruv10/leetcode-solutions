class Solution {
    public boolean canMakeSubsequence(String str1, String str2) {
        int n=str1.length();
        int m=str2.length();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<n;i++){
            char ch=str1.charAt(i);
            sb.append(ch);
            if(ch=='z'){
                sb.append('a');
            }else{
                sb.append((char)(ch+1));
            }
        }
        int i=0;
        int j=0;
        while(i<sb.length() && j<m){
            if(sb.charAt(i)==str2.charAt(j)){
                j++;
                i=(i/2+1)*2;
            }else{
                i++;
            }
        }
        return j==m;
    }
}