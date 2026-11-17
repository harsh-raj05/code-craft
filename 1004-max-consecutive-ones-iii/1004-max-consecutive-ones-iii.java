class Solution {
    public int longestOnes(int[] nums, int k) {
        int lt=0, zero=0, maxlen=0;

        for (int rt=0; rt<nums.length; rt++){
            if (nums[rt] == 0){
                zero++;
            }

            while (zero> k){
                if (nums[lt] == 0){
                    zero--;
                }
                lt++;
            }

            maxlen= Math.max(maxlen,rt-lt+1);
        }

        return maxlen;
    }
}