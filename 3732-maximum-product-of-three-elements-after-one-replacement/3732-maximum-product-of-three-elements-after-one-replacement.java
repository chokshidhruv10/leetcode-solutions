class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        long maxvalue=Long.MIN_VALUE;
        long m=(long)1e5;
        long n=(long)-1e5;
        long product1=(long)nums[0]*nums[1]*m;
        long product2=(long)nums[nums.length-1]*nums[nums.length-2]*m;
        long product3=(long)nums[0]*nums[nums.length-1]*n;
        maxvalue=Math.max(product1,Math.max(product2,product3));
        return maxvalue;
    }
}