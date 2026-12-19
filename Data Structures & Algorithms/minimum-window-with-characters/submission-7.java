class Solution {
    public String minWindow(String s, String t) {

        int [] freq = new int[128];
        for(char ch : t.toCharArray()){
            freq[ch]++;
        } 
        int l = 0 , r = 0, count = t.length();
        int minLen = Integer.MAX_VALUE;
        int start = 0;

        for(  r = 0 ; r < s.length(); r++){

            if(freq[s.charAt(r)] > 0){
                count--;
            }
            freq[s.charAt(r)]--;

            while(count == 0){
               // System.out.println("count at :" + l + " " + r + " " + count);
                if(minLen > r - l + 1){
                    start = l;
                    minLen = r - l + 1;
                }
                freq[s.charAt(l)]++;
                if(freq[s.charAt(l)] > 0)
                    count++;
                l++;
            }

        }
        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }
}
