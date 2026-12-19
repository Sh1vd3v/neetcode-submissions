class Solution {
    public int lengthOfLongestSubstring(String s) {

        HashMap<Character, Integer> hm = new HashMap<>();


        int left = 0, i;
        int max = 0 ;


        for(i = 0 ; i < s.length(); i++){

            if(hm.containsKey(s.charAt(i))){
                max = Math.max(max, i - left);

                int ind = hm.get(s.charAt(i));
                while(left <= ind){
                    hm.remove(s.charAt(left++));
                }

                hm.put(s.charAt(i), i);
            }
            else {
                hm.put(s.charAt(i), i);
            }

        }

        System.out.println(max);

        return max > i - left ? max : i-left;
        
        
    }
}
