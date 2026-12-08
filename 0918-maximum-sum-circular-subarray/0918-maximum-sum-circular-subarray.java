class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        
        int sum= nums[0];
        int best1= nums[0], ans1= nums[0];
        int best2= nums[0], ans2= nums[0];

        for (int i= 1; i< nums.length; i++){
            int x= nums[i];
            sum+= nums[i];

            best1= Math.max(x, best1+x);
            ans1= Math.max(ans1, best1);

            best2= Math.min(x, best2+x);
            ans2= Math.min(ans2, best2);
            
        }

        if (ans1< 0){
            return ans1;
        }

        return Math.max(ans1, sum- ans2);
    }
}