class Solution {
    public int maxArea(int[] height) {
        
        int i= 0;
        int j= height.length- 1;
        int maxWater= 0;

        while ( i< j){
            int minHt= Math.min(height[i], height[j]);
            int width= j - i;
            maxWater= Math.max(maxWater, minHt* width);

            if (height[i] < height[j]){
                i++ ;
            } else{
                j-- ;
            }
        }

        return maxWater;
    }
}