class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        int ans[][] = new int[image.length][image.length];
       
        for(int j=0; j<image.length; j++){
        for(int i=0; i<image.length; i++){
            if(image[j][image.length-1-i] == 1){
                ans[j][i] = 0;
            }
            else{
                ans[j][i]= 1;
            }
        }
        }
        return ans;
        }
}