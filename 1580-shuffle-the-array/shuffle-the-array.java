class Solution {
    public int[] shuffle(int[] nums, int n) {
        int k = nums.length;
        int[] ans = new int[k];
        int temp = 0;
        int tempx = (k/2);
        for(int i=0;i<k;i++){
            if(i%2==0){
                ans[i]=nums[i-temp];
                temp++;
            }
            else{
                ans[i]= nums[tempx];
                tempx++;
            }
        }
        return ans;
    }
}