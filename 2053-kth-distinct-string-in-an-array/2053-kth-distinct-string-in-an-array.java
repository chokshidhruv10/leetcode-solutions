class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map=new HashMap<>();
        for(String ch:arr){
            if(map.containsKey(ch)){
                map.put(ch,map.get(ch)+1);
            }else{
                map.put(ch,1);
            }
        }
        int count=1;
        for(int i=0;i<arr.length;i++){
            if(map.get(arr[i])==1){
                if(count==k){
                    return arr[i];
                }else{
                    count++;
                }
            }
        }
        return "";
    }
}