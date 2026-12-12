class Solution {
    public void rotate(int[] nums, int k) {
        
        int n= nums.length;
        k= k% n;
        rev (nums, 0, n);
        rev (nums, 0, k);
        rev (nums, k, n);
    }

    public void rev(int[] arr, int l, int r){
        
        int left= l;
        int right= r- 1;

        while (left< right){
            int temp= arr[left];
            arr[left]= arr[right];
            arr[right]= temp;
            left++;
            right--;
        }
    }
}