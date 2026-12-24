class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        
        HashMap<Integer, Integer> map= new HashMap<>();

        for (int n: arr){
            map.put(n, map.getOrDefault(n, 0)+ 1);
        }

        HashSet<Integer> seen= new HashSet<>();
        for (Integer val: map.values()){
            if (!seen.add(val)){
                return false;
            }
        }
        
        return true;
    }
}