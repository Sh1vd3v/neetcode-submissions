class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer,Integer> cnt = new HashMap<>();

        for(int num : nums){
            cnt.put(num, cnt.getOrDefault(num,0)+ 1);
        }

        List<Integer>[] freq = new List[nums.length + 1];
         for (int i = 0; i < freq.length; i++) {
            freq[i] = new ArrayList<>();
        }

        for(Map.Entry<Integer, Integer> ent : cnt.entrySet()){
            freq[ent.getValue()].add(ent.getKey());
        }

        int [] res = new int[k];
        int index = 0;
        for(int i = freq.length - 1; i>=0; i--){
            for(int n : freq[i]){
                res[index++] = n;
                if(index == k) return res;
            }
        }

        return res;
        
    }
}
