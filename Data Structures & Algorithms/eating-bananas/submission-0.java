class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int max = Integer.MIN_VALUE;
        int ans = -1;
        for(int i = 0 ; i < piles.length; i++)
             max = Math.max(piles[i], max);

        int low = 1 , high = max;

        while(low<=high){
            int mid = low + (high - low)/2;
            if(isPossible(mid,piles, h)){
                ans = mid;
                high = mid-1;
            }
            else low = mid +1;
        }


        return ans;
    }


    public boolean isPossible(int speed,int[] arr, int limit){
        int ans = 0 ;


        for(int i = 0 ; i < arr.length ; i++){
            ans = ans + (arr[i]/speed);
            if(arr[i]%speed > 0) ans ++;

            if(ans > limit) return false;
        }

        if(ans > limit) return false;
        else return true;


    }
}
