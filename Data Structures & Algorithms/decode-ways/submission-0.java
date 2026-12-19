class Solution {
    public int numDecodings(String s) {
        if (s.charAt(0) == '0') return 0;

        int n = s.length();

        int [] dp = new int [n+1];

        dp[0] = 1; dp[1] = 1;

        for(int i = 2; i <= n ; i++){
            char ch = s.charAt(i-1);

            if(ch >= '1' && ch <= '9') dp[i] += dp[i-1];

            if(s.charAt(i-2) == '1' || ( s.charAt(i-2) == '2' && ch <='6'))
                dp[i] += dp[i-2];
        }

        return dp[n];

    }
}
