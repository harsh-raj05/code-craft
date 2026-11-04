class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int n=nums.length;
        Arrays.sort(nums);
        int csum=nums[0]+nums[1]+nums[2];
        for (int i=0;i<n-2;i++){
            int lt=i+1;
            int rt=n-1;
            while (lt<rt){
                int currSum=nums[i]+nums[lt]+nums[rt];
                if (currSum==target){
                    return target;
                } else if (Math.abs(currSum-target)<Math.abs(csum-target)){
                    csum=currSum;
                } 
                if (currSum<target){
                    lt++;
                } else{
                    rt--;
                }
            }
        }
        return csum;
    }
}