class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        Map<String, List<String>> map = new HashMap<>();

        for(String str : strs){
            int [] cnt = new int[26];

            for(char c : str.toCharArray()){
                cnt[c - 'a']++;
            }

            String keys = Arrays.toString(cnt);
            map.putIfAbsent(keys, new ArrayList<String>());
            map.get(keys).add(str);
        }
        List<List<String>> ans = new ArrayList<>();
        for(Map.Entry<String, List<String>> ent : map.entrySet()){
            ans.add(ent.getValue());
        }
        return ans;
    }
}
