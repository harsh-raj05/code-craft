class Solution {
    public int longestSubarray(int[] nums) {
        
        int lt= 0;
        int zero=0;
        int maxLen= 0;

        for (int rt= 0; rt< nums.length; rt++){
            if (nums[rt]== 0){
                zero++;
            }

            while (zero> 1){
                if (nums[lt]== 0){
                    zero--;
                }
                lt++;
            }
            maxLen= Math.max(maxLen, rt- lt+ 1);
        }

        return maxLen- 1;
    }
}