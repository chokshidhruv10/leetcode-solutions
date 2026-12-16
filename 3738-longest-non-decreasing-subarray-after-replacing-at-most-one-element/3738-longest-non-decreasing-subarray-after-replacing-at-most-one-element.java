class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        ArrayList<Integer> list = new ArrayList<>();
        int left = 0;
        int right = 1;
        while (right < n) {
            if (nums[right] >= nums[right - 1]) {
                right++;
            } else {
                list.add(right - left);
                left = right;
                right++;
            }
        }
        list.add(right - left);
        int max = Collections.max(list);
        int[] l = new int[n];
        int[] r = new int[n];
        l[0] = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                l[i] = l[i - 1] + 1;
            } else {
                l[i] = 1;
            }
        }
        r[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                r[i] = r[i + 1] + 1;
            } else {
                r[i] = 1;
            }
        }
        for (int i = 0; i < n; i++) {
            max = Math.max(max, Math.min(n, l[i] + 1));
            max = Math.max(max, Math.min(n, r[i] + 1));
            if (i > 0 && i < n - 1 && nums[i - 1] <= nums[i + 1]) {
                max = Math.max(max, l[i - 1] + 1 + r[i + 1]);
            }
        }
        return max;
    }
}