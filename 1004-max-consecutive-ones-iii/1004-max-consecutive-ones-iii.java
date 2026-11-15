class Solution {
    public int longestOnes(int[] nums, int k) {
        
        int zero= 0;
        int low= 0;
        int maxlen= 0;

        for (int high=0;high<nums.length;high++){
            if (nums[high]==0){
                zero++;
            }

            while (zero>k){
                if (nums[low]==0){
                    zero--;
                }
                low++;
            }

            maxlen=Math.max(maxlen,high-low+1);
        }

        return maxlen;
    }
}