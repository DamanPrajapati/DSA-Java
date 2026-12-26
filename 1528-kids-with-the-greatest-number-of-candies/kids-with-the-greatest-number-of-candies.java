class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int n = candies.length;
        int max = extraCandies;
        int temp = 0;
        int rmax = 0;
        List<Boolean> result = new ArrayList<>();
        for(int i=0;i<n;i++){
            if(candies[i]>=rmax){
                rmax=candies[i];
            }
        }
        for(int i=0;i<n;i++){
            max+=candies[i];
            if(max>=rmax){
                result.add(true);
            }
            else{
                result.add(false);
            }
            max=extraCandies;
        }
        return result;
    }
}