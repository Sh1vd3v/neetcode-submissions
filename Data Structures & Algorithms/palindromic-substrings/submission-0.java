class Solution {
    public int countSubstrings(String s) {

        int n = s.length();
        
        int ans = 0 ;
        int [][] dp = new int[n+1][n+1];

        for(int i = 0; i <= n ; i++){
            for(int k = 0, l = i ; l < n ; k++, l++ ){
                if( k == l) {
                    dp[k][l] = 1;
                    ans++;
                }
                else if ( i == 1){
                    if(s.charAt(k) == s.charAt(l)){
                        dp[k][l] = 2;
                        ans++;
                    }
                }
                else {
                    if(s.charAt(k) == s.charAt(l) && dp[k+1][l-1] > 0){
                        dp[k][l] = 2 + dp[k+1][l-1];
                        ans++;
                    }
                }
            }
        }

        return ans;
        
    }
}
