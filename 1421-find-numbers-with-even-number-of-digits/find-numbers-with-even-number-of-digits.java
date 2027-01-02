class Solution {
    public int findNumbers(int[] nums) {
        int temp = 0;
        int out = 0;
        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            for (int j = 0; num > 0; j++) {
                num = num / 10;
                temp++;
            }
            num = 0;
            if (temp % 2 == 0) {
                out++;
            }
            temp = 0;
        }
        return out;
    }
}