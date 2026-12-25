class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> a = new ArrayList<>();
        int sum = 0,lastsum = 0,large = 0;
        for(int i=0; i<candies.length; i++){
            if(large<candies[i]){
                large = candies[i];
            }
        }
        for(int i=0; i<candies.length; i++){
            sum = candies[i]+extraCandies;
            if(large<=sum){
                a.add(true);
            }
            else{
                a.add(false);
            }
        }
        return a;
    }
}