class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        HashSet<String> hs = new HashSet<>(wordDict);

        int n = s.length();

        int [] dp = new int[n+1];
        //System.out.println(n);
        dp[0] = 1;

        for(int i =1 ; i <= n ; i++ ){
            for(int j = 0 ; j <= i ; j++){
                
                //System.out.println(s.substring(j,i));
                if( dp[j] == 1 && hs.contains(s.substring(j, i))){
                    dp[i] = 1;
                }
                if(dp[i] == 1) break;
            }
            //System.out.println();
        }   

        return dp[n] == 1 ? true : false;
    }

}
