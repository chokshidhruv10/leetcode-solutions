class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(char ch='A';ch<='Z';ch++){
            map.put(ch,0);
        }
        int left=0;
        int maxfrequency=0;
        int windowsize;
        int ans=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            map.put(ch,map.get(ch)+1);
            maxfrequency=Math.max(maxfrequency,map.get(ch));
            windowsize=i-left+1;
            if(windowsize-maxfrequency>k){
                char remove=s.charAt(left);
                map.put(remove,map.get(remove)-1);
                left++;
            }
            windowsize=i-left+1;
            ans=Math.max(ans,windowsize);
        }
        return ans;
    }
}