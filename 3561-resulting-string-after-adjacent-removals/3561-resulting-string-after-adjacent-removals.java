class Solution {
    public String resultingString(String s) {
        StringBuilder sb=new StringBuilder(s);
        for(int i=0;i<sb.length()-1;i++){
            char ch1=sb.charAt(i);
            char ch2=sb.charAt(i+1);
            if(Math.abs(ch1-ch2)==1 || Math.abs(ch1-ch2)==25){
                sb.deleteCharAt(i+1);
                sb.deleteCharAt(i);
                i=Math.max(-1,i-2);
            }else{
                continue;
            }
        }
        return sb.toString();
    }
}