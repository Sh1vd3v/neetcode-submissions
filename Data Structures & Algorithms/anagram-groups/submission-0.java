class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map < String, List<String>> mp = new HashMap<>();

        for(String str : strs){
            int[] alpha = new int[26];
            for(char c : str.toCharArray()){
                alpha[c - 'a']++;
            }
            String key = Arrays.toString(alpha);

            mp.putIfAbsent(key, new ArrayList<>());
            mp.get(key).add(str);
        }

        return new ArrayList<>(mp.values());

        
    }
}
