class Solution {
    public String longestPalindrome(String s) {


        int n = s.length();
        int maxLen = Integer.MIN_VALUE;
        String ans = "" ;
        int [][] dp = new int[n+1][n+1];

        for(int i = 0; i <= n ; i++){
            for(int k = 0, l = i ; l < n ; k++, l++ ){
                if( k == l) dp[k][l] = 1;
                else if ( i == 1){
                    if(s.charAt(k) == s.charAt(l)){
                        dp[k][l] = 2;
                    }
                }
                else {
                    if(s.charAt(k) == s.charAt(l) && dp[k+1][l-1] > 0){
                        dp[k][l] = 2 + dp[k+1][l-1];
                    }
                }

                if(dp[k][l] > maxLen){
                    int ind = l - dp[k][l] + 1;
                    maxLen = dp[k][l];
                    ans = s.substring(ind, l+1);
                }
            }
        }

        return ans;

    }
}
