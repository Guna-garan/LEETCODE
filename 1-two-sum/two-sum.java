class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        HashMap<Integer, Integer> m = new HashMap<>();
        for(int i = 0;i < n;i++){
            m.put(nums[i], i);
        }
        for(int i = 0; i < n;i++){
            int complement = target - nums[i];
            if(m.containsKey(complement) && m.get(complement) != i){
                return new int[]{i, m.get(complement)};
            }
        }
        return new int[]{};
    }
}