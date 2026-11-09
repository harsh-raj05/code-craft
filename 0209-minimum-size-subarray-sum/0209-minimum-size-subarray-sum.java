class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int lt=0,sum= 0;
        int min=Integer.MAX_VALUE;
        for (int rt=0;rt<nums.length;rt++){
            sum+=nums[rt];
            while (sum>=target) {
                min=Math.min(min,rt-lt+1);
                sum-=nums[lt];
                lt++;
            }
        }
        return min==Integer.MAX_VALUE?0:min;
    }
}