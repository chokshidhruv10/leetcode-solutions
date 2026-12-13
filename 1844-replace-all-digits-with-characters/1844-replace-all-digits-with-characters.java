class Solution {
    public String replaceDigits(String s) {
        char letter='a';
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch>='a' && ch<='z'){
                letter=ch;
                continue;
            }else if(ch>='0' && ch<='9'){
                char newchar=(char)(letter+(ch-'0'));
                s=s.replaceFirst(String.valueOf(ch),String.valueOf(newchar));
            }
        }
        return s;
    }
}