class Solution {
    public boolean isHappy(int n) {
        
        int slow= n, fast= n;

        while (fast!= 1){
            slow= fun(slow);
            fast= fun(fast);
            fast= fun(fast);
            if (slow== fast && fast!= 1){
                return false;
            }
        }
        
        return true;
    }

    public int fun(int n){
        int sum= 0;

        while (n> 0){
            int ld= n% 10;
            sum+=ld * ld;
            n/= 10;
        }

        return sum;
    }
}