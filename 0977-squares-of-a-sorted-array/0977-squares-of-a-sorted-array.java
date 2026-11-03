class Solution {
    public int[] sortedSquares(int[] nums) {
        int n=nums.length;
        List<Integer> pos=new ArrayList<>();
        List<Integer> neg=new ArrayList<>();
        for (int i=0;i<n;i++){
            if (nums[i]<0){
                neg.add(nums[i]);
            } else{
                pos.add(nums[i]);
            }
        }
        if (neg.size()==0){
            for (int i=0;i<n;i++){
                nums[i]=nums[i]*nums[i];
            }
            return nums;
        }
        if (pos.size()==0){
            for (int i=0;i<n;i++){
                neg.set(i,neg.get(i)*neg.get(i));
            }
            Collections.reverse(neg);
            for (int i=0;i<n;i++){
                nums[i]=neg.get(i);
            }
            return nums;
        }
        for (int i=0;i<neg.size();i++){
            neg.set(i,neg.get(i)*neg.get(i));
        }
        Collections.reverse(neg);
        for (int i=0;i<pos.size();i++){
            pos.set(i,pos.get(i)*pos.get(i));
        }
        int i=0,j=0,k=0;
        int n1=neg.size(),n2=pos.size();
        int[] res=new int[n1+n2];
        while (i<n1 && j<n2){
            if (neg.get(i)<=pos.get(j)){
                res[k++]=neg.get(i++);
            } else{
                res[k++]=pos.get(j++);
            }
        }
        while (i<n1){
            res[k++]=neg.get(i++);
        }
        while (j<n2){
            res[k++]=pos.get(j++);
        }
        return res;
    }
}