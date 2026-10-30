class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder res=new StringBuilder();
        for (int i=0;i<Math.min(word1.length(),word2.length());i++){
            res.append(word1.charAt(i));
            res.append(word2.charAt(i));
        }
        if (word1.length()>word2.length()){
            for (int i=word2.length();i<word1.length();i++){
                res.append(word1.charAt(i));
            }
        } else if (word2.length()>word1.length()){
            for (int i=word1.length();i<word2.length();i++){
                res.append(word2.charAt(i));
            }
        }
        return res.toString();
    }
}