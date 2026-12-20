class Solution {
    public boolean checkInclusion(String s1, String s2) {
        
        int [] c1 = new int[26];
        int [] c2 = new int[26];
        int n1 = s1.length();
        int n2 = s2.length();

        if(n1 > n2) return false;

        for(int i = 0 ; i < n1; i++){
            c1[s1.charAt(i) - 'a']++;
            c2[s2.charAt(i) - 'a']++;
        }

        for(int i = n1; i < n2; i++){
            if(isEqual(c1,c2)) return true;

            c2[s2.charAt(i) - 'a']++;
            c2[s2.charAt(i - n1) - 'a']--;

        }
        return isEqual(c1, c2);

    }

    private boolean isEqual(int [] s1, int [] s2){
        for(int i = 0 ; i < 26 ; i++){
            if(s1[i] != s2[i]) return false;
        }

        return true;
    }
}