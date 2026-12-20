class Solution {
    public long subArrayRanges(int[] nums) {
        long maxSum = subarraySum(nums, true);
        long minSum = subarraySum(nums, false);
        return maxSum - minSum;
    }
    private long subarraySum(int[] nums, boolean isMax){
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Stack<Integer> stack = new Stack<>();

        for(int i = 0; i < n;i++){
            while(!stack.isEmpty() && (isMax ? nums[stack.peek()] <= nums[i] : nums[stack.peek()] > nums[i])){
                stack.pop();
            }
            left[i] = stack.isEmpty() ? i + 1 : i - stack.peek();
            stack.push(i);
        }
        stack.clear();
        for(int i =n - 1; i >= 0; i--){
            while(!stack.isEmpty() && (isMax ? nums[stack.peek()] < nums[i] : nums[stack.peek()] >= nums[i])){
                stack.pop();
            }
            right[i] = stack.isEmpty() ? n - i : stack.peek() - i;
            stack.push(i);
        }
        long sum = 0;
        for(int i =0; i < n; i++){
            sum += (long)nums[i] * left[i] * right[i];
        }
        return sum;
    }
}