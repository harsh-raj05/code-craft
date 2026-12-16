class Solution {
    public int reverse(int x) {

        int rev= 0;
        int s= (x> 0)? 1: -1;
        x= Math.abs(x);

        while(x> 0){
            int ld= x% 10;
            int nrev= rev* 10+ ld;
            if ((nrev- ld)/ 10!= rev){
                return 0; 
            }
            rev= nrev;
            x/= 10;
        }

        return s* rev;
    }
}