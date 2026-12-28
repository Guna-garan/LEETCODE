class Solution {
    public int[] findErrorNums(int[] nums) {
        long n = nums.length;
        long expectedSum = n * (n + 1) / 2;
        long expectedSquareSum = n * (n + 1) * (2 * n + 1) / 6;
        long actualSum = 0;
        long actualSquareSum = 0;
        for(int num : nums) {
            actualSum += num;
            actualSquareSum += (long) num * num;
        }
        long diff = expectedSum - actualSum;
        long squareDiff = expectedSquareSum - actualSquareSum;
        long sum = squareDiff / diff;
        int missing = (int) ((diff + sum) / 2);
        int duplicate = (int) (sum - missing);
        return new int[]{duplicate, missing};
    }
}