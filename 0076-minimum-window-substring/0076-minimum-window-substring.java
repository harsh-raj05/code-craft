class Solution {
    public String minWindow(String s, String t) {
        int i= 0, res= Integer.MAX_VALUE, strt=0;
        int[] need= new int[256];
        int[] have= new int[256];

        for (int k= 0; k< t.length(); k++){
            need[t.charAt(k)]++;
        }

        for (int j= 0; j< s.length(); j++){
            have[s.charAt(j)]++;

            while (isValid(have, need)){
                int len= j-i+1;
                if (res > len){
                    res= len;
                    strt= i;
                }
                have[s.charAt(i)]--;
                i++;
            }
        }

        if (res== Integer.MAX_VALUE){
            return "";
        }

        return s.substring(strt, strt+res);
    }

    public boolean isValid(int[] have, int[] need){
        for (int i=0; i<256; i++){
            if (have[i]<need[i]){
                return false;
            }
        }
        return true;
    }
}