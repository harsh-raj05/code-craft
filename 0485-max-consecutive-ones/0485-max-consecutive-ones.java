class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
       int i=0;
       int n=nums.length;
       int max=0;
       int cnt=0;

       for (int j=0;j<n;j++){
        if (nums[j]==1){
            cnt++;
        }
        max=Math.max(max,cnt);
        if (nums[j]==0){
            cnt=0;
        }
       } 
       return max;
    }
}