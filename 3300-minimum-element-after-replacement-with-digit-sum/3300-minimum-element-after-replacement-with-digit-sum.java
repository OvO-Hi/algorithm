class Solution {
    public int minElement(int[] nums) {
        int minVal = Integer.MAX_VALUE;

        for (int num : nums) {
            int digitSum = getDigitSum(num);
            if (digitSum < minVal) {
                minVal = digitSum;
            }
        }

        return minVal;
    }

    private int getDigitSum(int num) {
        int sum = 0;
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        return sum;
    }
}
