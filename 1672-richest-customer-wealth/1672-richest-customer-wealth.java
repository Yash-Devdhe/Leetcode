class Solution {
    public int maximumWealth(int[][] accounts) {
        int sum = 0;
        int w = 0;
        for(int i=0; i<accounts.length; i++){
            for(int j=0; j<accounts[i].length; j++){
                sum+= accounts[i][j];
            }
            if(w<sum){
                w = sum;
            }
            sum = 0;

        }
        return w;

    }
}