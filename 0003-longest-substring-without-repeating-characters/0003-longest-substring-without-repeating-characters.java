class Solution {
    public int lengthOfLongestSubstring(String s) {
        int i=0;
        int n=s.length();
        HashSet<Character> set=new HashSet<>();
        int j=0;
        int maxlen=Integer.MIN_VALUE;

        while (j<n){
            while (set.contains(s.charAt(j))){
                set.remove(s.charAt(i));
                i++;
            }
            set.add(s.charAt(j));
            maxlen=Math.max(maxlen,j-i+1);
            j++;
        }

        return maxlen==Integer.MIN_VALUE?0:maxlen;
    }
}