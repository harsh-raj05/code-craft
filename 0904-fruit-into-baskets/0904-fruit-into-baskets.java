class Solution {
    public int totalFruit(int[] fruits) {
        int i=0;
        int j=0;
        int maxlen=Integer.MIN_VALUE;
        HashMap<Integer,Integer> map=new HashMap<>();

        while (j<fruits.length){
            map.put(fruits[j],map.getOrDefault(fruits[j],0)+1);
            while (map.size()>2){
                map.put(fruits[i],map.get(fruits[i])-1);
                if (map.get(fruits[i])==0){
                    map.remove(fruits[i]);
                }
                i++;
            }
            if (map.size()<=2){
                maxlen=Math.max(maxlen,j-i+1);
            }
            j++;
        }
        return maxlen==Integer.MIN_VALUE?-1:maxlen;
    }
}