class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(char ch:s.toCharArray()){
            if(map.containsKey(ch)){
                map.put(ch,map.get(ch)+1);
            }else{
                map.put(ch,1);
            }
        }
        HashSet<Character> set=new HashSet<>();
        for(char ch:s.toCharArray()){
            set.add(ch);
        }
        int count=0;
        if(set.size()>k){
            ArrayList<Integer> list=new ArrayList<>(map.values());
            Collections.sort(list);
            for(int i=0;i<set.size()-k;i++){
                count+=list.get(i);
            }
        }
        return count;
    }
}