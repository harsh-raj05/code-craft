class Solution {
    public void sortColors(int[] nums) {
        int n= nums.length;
        int lw=0;
        int md=0;
        int hg=n-1;
        while (md<=hg){
            if (nums[md]==0){
                int temp=nums[md];
                nums[md]=nums[lw];
                nums[lw]=temp;
                lw++;
                md++;
            } else if (nums[md]==1){
                md++;
            } else{
                int temp=nums[md];
                nums[md]=nums[hg];
                nums[hg]=temp;
                hg--;
            }
        }
    }
}