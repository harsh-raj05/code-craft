class Solution {
    public int maxAbsoluteSum(int[] nums) {

        int x= Math.abs(maxPosSum(nums));
        int y= Math.abs(maxNegSum(nums));
        
        return Math.max(x, y);
    }

    public int maxPosSum(int[] arr){

        int best= arr[0];
        int ans= arr[0];

        for (int i= 1; i< arr.length; i++){
            int x= arr[i];
            int y= best+ arr[i];
            best= Math.max(x, y);
            ans= Math.max(ans, best);
        }

        return ans;
    }

    public int maxNegSum(int[] arr){

        int best= arr[0];
        int ans= arr[0];

        for (int i= 1; i< arr.length; i++){
            int x= arr[i];
            int y= best+ arr[i];
            best= Math.min(x, y);
            ans= Math.min(ans, best);
        }

        return ans;
    }
}