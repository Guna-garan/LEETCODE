class Solution {
    public int[] shuffle(int[] nums, int n) {
        int len = nums.length;
        int[] res = new int[len];
        int j = 0;
        for(int i = 0; i < n && n < len; i++, n++){
            res[j++] = nums[i];
            res[j++] = nums[n];
        }
        return res;
    }
}