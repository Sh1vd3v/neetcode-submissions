class Solution {
    public int coinChange(int[] coins, int amount) {

        int [] dp = new int [amount+1];
        Arrays.fill(dp, amount + 1);
        
        dp[0] = 0;

        for(int i = 1 ; i <= amount; i++){
            int min = Integer.MAX_VALUE;
            for(int nums : coins){
                if(i - nums == 0) min = 0;
                else if (i - nums > 0){
                    min = Math.min(min, dp[i-nums] == 0 ? Integer.MAX_VALUE : dp[ i - nums]);
                }
            }
            
            dp[i] = min == Integer.MAX_VALUE  ? amount + 1 : min + 1;
           // print(dp);
        }

        return dp[amount] > amount ? -1 : dp[amount];
        
    }

    public void print(int [] arr){
        for(int i = 0 ; i< arr.length; i++){
            System.out.print(arr[i] +" ");
        }
        System.out.println();
    }
}
