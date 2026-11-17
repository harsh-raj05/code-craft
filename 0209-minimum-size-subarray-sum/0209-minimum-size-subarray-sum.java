class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int i=0, minlen= Integer.MAX_VALUE, sum=0;

        for (int j=0;j<nums.length;j++){
            sum+= nums[j];

            while (sum>= target){
                minlen= Math.min(minlen, j-i+1);
                sum-= nums[i];
                i++;
            }
        }

        return minlen==Integer.MAX_VALUE?0:minlen;
    }
}