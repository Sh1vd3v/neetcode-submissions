class Solution {
    public int longestConsecutive(int[] nums) {

        HashSet<Integer> map = new HashSet<>();


        for(int num : nums) map.add(num);

        int max = 0;

        for(int num : nums){
            int maxi = 0 ;

            if(!map.contains(num - 1)){
                maxi++;
                int j = num;
                while(true){
                    if( map.contains(++j)) maxi++;
                    else break;
                    
                }

                max = Math.max(maxi , max);
            }
        }

        return max;
        
    }
}
