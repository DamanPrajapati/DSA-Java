class Solution {
    public int largestAltitude(int[] gain) {
        int n = gain.length;
        int[] ans = new int[n + 1];
        ans[0] = 0;
        int max = 0;
        for (int i = 0; i < n; i++) {
            ans[i + 1] = ans[i] + gain[i];
        }
        for (int j = 0; j < n + 1; j++) {
            if (ans[j] > max) {
                max = ans[j];
            }
        }
        return max;
    }
}