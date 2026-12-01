class Solution {
    public int numberOfSubstrings(String s) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(char ch='a';ch<='c';ch++){
            map.put(ch,-1);
        }
        int left=0;
        int sum=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            map.put(ch,i);
            if(map.get('a')>=0 && map.get('b')>=0 && map.get('c')>=0){
                int min=Collections.min(map.values());
                sum+=1+(min-left);
            }
        }
        return sum;
    }
}