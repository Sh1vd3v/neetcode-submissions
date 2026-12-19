class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String, List<String>> hm = new HashMap<>();

        for(String str : strs){

            int[] cnt = new int[26];

            for(char ch : str.toCharArray()){
                cnt[ch -'a']++;
            }

            String key = Arrays.toString(cnt);

            if(hm.containsKey(key)){
                hm.get(key).add(str);
            }
            else{
                hm.put(key, new ArrayList<String>());
                hm.get(key).add(str);
            }
            
        }

        List<List<String>> ans = new ArrayList<>();

            for(Map.Entry<String, List<String>> ent : hm.entrySet()){
                ans.add(ent.getValue());
            }


            return ans;


        
        
    }
}
