class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        int[][] ans = new int[image.length][];
        for(int i=0;i<image.length;i++){
            ans[i] = new int[image[i].length];
            int count=0;
            for(int j=0;j<image[i].length;j++){
                ans[i][j]=image[i][image[i].length-1-count];
                count++;
            }
        }
        for(int i=0;i<ans.length;i++){
            for(int j=0;j<ans[i].length;j++){
                if(ans[i][j]==0){
                    ans[i][j]=1;
                }
                else{
                    ans[i][j]=0;
                }
            }
        }
        return ans;
    }
}