class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        HashMap<Integer, Integer> hm = new HashMap<>();

        for(int num : nums){
            hm.put(num, hm.getOrDefault(num, 0) + 1);
        }

        for(Map.Entry<Integer, Integer> ent : hm.entrySet()){
            System.out.println(ent.getKey());
        }

        List<Integer>[] freq = new ArrayList[nums.length];

        for(int i = 0 ; i < nums.length; i++){
            freq[i] = new ArrayList<>();
        }

        for(Map.Entry<Integer, Integer> ent : hm.entrySet()){
            freq[ent.getValue() - 1].add(ent.getKey());
        }

        int[] res = new int[k];
        int index = 0;
        for(int i = nums.length - 1 ; i >= 0; i--){
            for(int num : freq[i]){
                res[index++] = num;
                if (index == k) return res ;
            }
        }

        return res;
        
    }
}
