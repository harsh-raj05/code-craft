class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq=new int[26];
        int l=0;
        int maxC=0;
        int maxLen=0;

        for(int r=0;r<s.length();r++){
            freq[s.charAt(r)-'A']++;
            maxC=Math.max(maxC,freq[s.charAt(r)-'A']);

            while((r-l+1)-maxC>k){
                freq[s.charAt(l)-'A']--;
                l++;
            }
            
            maxLen=Math.max(maxLen,r-l+1);
        }
        return maxLen;
    }
}