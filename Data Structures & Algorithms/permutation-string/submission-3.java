class Solution {
    public boolean checkInclusion(String s1, String s2) {

        HashSet<Character> h = new HashSet<>();
        int [] freq = new int [26];
        for(char c : s1.toCharArray()){
            h.add(c);
            freq[c-'a']++;
        }

        int count = s1.length();

        int l = 0 , r = 0;

        for(r = 0 ; r < s2.length(); r++){

            char ch = s2.charAt(r);

            if(h.contains(ch)){
                freq[ch - 'a']--;
                //System.out.println("char found : " + ch);
                while(freq[ch-'a'] < 0){
                    freq[s2.charAt(l) - 'a']++;

                    if(h.contains(s2.charAt(l))) count++;
                    l++;
                }

                count--;

                if(count == 0 ) return true;

            }
            else{
                if(count < s1.length()){
                    while(l < r){
                        if(h.contains(s2.charAt(l))) count++;
                        freq[s2.charAt(l) - 'a']++;
                        l++;
                    }
                }
            }

        }
        return false;
    }
}
