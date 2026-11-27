class Solution {
    public int findDuplicate(int[] nums) {
        Arrays.sort(nums);

        int i= 0,j= 1;
        int n= nums.length;
        
        while ( i<n && j<n){
            if ( nums[i]== nums[j]){
                return nums[i];
            } else{
                i++;
                j++;
            }
        }

        return -1;
    }
}