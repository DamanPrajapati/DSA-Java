class Solution {
    public int maximumWealth(int[][] accounts) {
        int m = accounts.length;
        int max=0;
        int temp=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<accounts[i].length;j++){
                max+=accounts[i][j];
            }
            if(i==0){
                temp = max;
            }
            if(max>=temp){
                temp=max;
            }
            max=0;
        }
        return temp;
    }
}