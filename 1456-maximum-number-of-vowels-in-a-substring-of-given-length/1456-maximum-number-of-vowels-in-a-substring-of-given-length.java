class Solution {
    public int maxVowels(String s, int k) {
        
        char[] arr= s.toCharArray();

        int cnt= 0;
        for (int i= 0; i< k; i++){
            if (checkVowel(arr[i])){
                cnt++;
            }
        }

        int maxVow= cnt;

        for (int i= k; i< arr.length; i++){
            if (checkVowel(arr[i])){
                cnt++;
            }
            if (checkVowel(arr[i- k])){
                cnt--;
            }
            maxVow= Math.max(maxVow, cnt);
        }

        return maxVow;
    }

    public boolean checkVowel(char c){
        if ("aeiou".indexOf(c) != -1){
            return true;
        }

        return false;
    }
}