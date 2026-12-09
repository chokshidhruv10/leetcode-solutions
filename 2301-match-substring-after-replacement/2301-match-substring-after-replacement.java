class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        HashMap<Character,HashSet<Character>> map=new HashMap<>();
        for(char[] row:mappings){
            map.putIfAbsent(row[0], new HashSet<>());
            map.get(row[0]).add(row[1]);
        }
        for(int i=0;i<=s.length()-sub.length();i++){
            boolean flag=true;
            for(int j=0;j<sub.length();j++){
                char ch1=s.charAt(i+j);
                char ch2=sub.charAt(j);
                if(ch1!=ch2 && (!map.containsKey(ch2) || !map.get(ch2).contains(ch1))){
                    flag=false;
                    break;
                }
            }
            if(flag){
                return true;
            }
        }
        boolean isequal=s.contains(sub);
        return isequal;
    }
}