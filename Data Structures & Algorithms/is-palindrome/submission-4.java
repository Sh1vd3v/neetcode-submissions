class Solution {
    public boolean isPalindrome(String s) {
        int low = 0 , high = s.length() - 1;
        String str = s.toLowerCase();
        
        while(low < high){
            while( low < high && !(str.charAt(low) >='a' && str.charAt(low) <='z')  && !(str.charAt(low) >='0' && str.charAt(low) <='9'))
                low++;
            
            while(low < high && !(str.charAt(high) >='a' && str.charAt(high) <='z') && !(str.charAt(high) >='0' && str.charAt(high) <='9')){
                high--;
            }

            if(str.charAt(low) != str.charAt(high))
            {
                
                return false;
           
            }
                 low++;
                high--;
        }
        return true;
    }
}
