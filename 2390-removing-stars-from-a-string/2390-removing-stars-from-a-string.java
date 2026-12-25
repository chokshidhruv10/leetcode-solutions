class Solution {
    public String removeStars(String s) {
        Stack<Character> st=new Stack<>();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(!st.isEmpty() && ch=='*'){
                st.pop();
            }
            else if(ch!='*'){
                st.push(ch);
            }
        }
        while(!st.isEmpty()){
            sb.append(st.peek());
            st.pop();
        }
        String ans=sb.reverse().toString();
        return ans;
    }
}