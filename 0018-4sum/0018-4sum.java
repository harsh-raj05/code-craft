class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        int n=nums.length;
        Arrays.sort(nums);
        List<List<Integer>> res=new ArrayList<>();
        for (int i=0;i<n-3;i++){
            if (i>0 && nums[i]==nums[i-1]) continue;
            for (int j=i+1;j<n-2;j++){
                if (j>i+1 && nums[j]==nums[j-1]) continue;
                int lt=j+1;
                int rt=n-1;
                while (lt<rt){
                    long sum=(long)nums[i]+nums[j]+nums[lt]+nums[rt];
                    if (sum==target){
                        res.add(Arrays.asList(nums[i],nums[j],nums[lt],nums[rt]));
                        while (lt<rt && nums[lt]==nums[lt+1]) lt++;
                        while (lt<rt && nums[rt]==nums[rt-1]) rt--;
                        lt++;
                        rt--;
                    } else if (sum<target){
                        lt++;
                    } else{
                        rt--;
                    }
                }
            }
        }
        return res;
    }
}