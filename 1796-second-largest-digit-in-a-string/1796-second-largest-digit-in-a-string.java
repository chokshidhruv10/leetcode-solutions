class Solution {
    public int secondHighest(String s) {
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch>='0' && ch<='9'){
                int num=Character.getNumericValue(ch);
                if(!list.contains(num)){
                    list.add(num);
                }
            }
        }
        if(list.size()<2){
            return -1;
        }
        int[] ans=new int[list.size()];
        for(int i=0;i<ans.length;i++){
            ans[i]=list.get(i);
        }
        Arrays.sort(ans);
        return ans[ans.length-2];
    }
}