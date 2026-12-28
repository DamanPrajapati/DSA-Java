class Solution {
    public int[] createTargetArray(int[] nums, int[] index) {
        int n = nums.length;
        int[] ans = new int[n];
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (ans[index[i]] == 0 && count == 0) {
                ans[index[i]] = nums[i];
                count++;
            }
            for (int j = i; j > index[i]; j--) {
                ans[j] = ans[j - 1];
            }
            ans[index[i]] = nums[i];
        }
        return ans;
    }
}