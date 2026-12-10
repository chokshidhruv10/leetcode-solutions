
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int[] row:operations){
            int old=row[0];
            int newNum=row[1];
            int index=map.get(old);
            nums[index]=newNum;
            map.remove(old);
            map.put(newNum,index);
        }
        return nums;
    }
}
