class Solution {
    public int longestConsecutive(int[] nums) {

        HashSet <Integer> hs = new HashSet<>();

        for(int i = 0 ; i < nums.length; i++){
            hs.add(nums[i]);
        }

        int max = 0 ;
        for(int i = 0 ; i < nums.length ; i++){

            int maxi = 0;
            if(!hs.contains(nums[i]-1)){
                int x = nums[i];
                while(true){
                    maxi++;
                    if(!hs.contains(++x))
                        break;
                }
                if(max < maxi) max = maxi;
            }

        }

        return max;
        
    }
}
