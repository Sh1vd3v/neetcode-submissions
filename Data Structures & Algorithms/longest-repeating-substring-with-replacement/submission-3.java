class Solution {
    public int characterReplacement(String s, int k) {

        int [] freq = new int [26];

        int l = 0 , r = 0 ;
        int maxFreq = 0;

        int ans = 0;
        while(r < s.length()){
            freq[s.charAt(r) - 'A']++;
            if(freq[s.charAt(r) - 'A'] > maxFreq){
                maxFreq = freq[s.charAt(r) - 'A'];   
            }
            if(r - l + 1 - maxFreq > k){
                freq[s.charAt(l) -'A']--;
                l++;
            }
            else{
                ans = Math.max(ans, r-l + 1 );
            }
            r++;




            // if(r-l+1 - maxFreq(freq) > k){
            //     freq[s.charAt(l) - 'A']--;
            //     l++;
            // }
            // else{
            //     ans = Math.max(ans, r - l + 1);
            // }
            // r++;
        }

        return ans;
        
    }

    public int maxFreq(int[] arr){
        int max = 0;
        for(int i = 0 ; i < 26 ; i++){
            max = Math.max(max, arr[i]);
        }

        return max;
    }
}
