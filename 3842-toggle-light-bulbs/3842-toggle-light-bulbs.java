class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> ans=new ArrayList<>();
        for(int num:bulbs){
            if(ans.contains(num)){
                ans.remove(Integer.valueOf(num));
            }else{
                ans.add(num);
            }
        }
        Collections.sort(ans);
        return ans;
    }
}