class Solution {
    public String simplifyPath(String path) {
        StringBuilder sb=new StringBuilder();
        Stack<Character> st=new Stack<>();
        path = path + "/";
        for(int i=0;i<path.length();i++){
            char ch=path.charAt(i);
            if(ch=='/'){
                StringBuilder seg=new StringBuilder();
                while(!st.isEmpty() && st.peek()!='/'){
                    seg.append(st.pop());
                }
                String s=seg.reverse().toString();
                if(s.equals("..")){
                    if(st.size()>1){
                        st.pop();
                        while(st.peek()!='/'){
                            st.pop();
                        }
                    }
                }else if(!s.isEmpty() && !s.equals(".")){
                    for(char c : s.toCharArray()){
                        st.push(c);
                    }
                    st.push('/');
                }
                if(st.isEmpty()){
                    st.push('/');
                }
            }
            else{
                st.push(ch);
            }
        }
        while(!st.isEmpty()){
            sb.append(st.peek());
            st.pop();
        }
        String ans=sb.reverse().toString();
        if(ans.length()>1 && ans.charAt(ans.length()-1)=='/'){
            ans=ans.substring(0,ans.length()-1);
        }
        return ans;
    }
}