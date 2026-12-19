class Solution {

    public String encode(List<String> strs) {

        StringBuilder res = new StringBuilder();

        for( String str : strs){
            res.append('#');
            res.append(str.length());
            res.append('#');
            res.append(str);
        }
        
        System.out.println(res.toString());
        return res.toString();

    }

    public List<String> decode(String str) {
        
        List<String> res = new ArrayList<>();

        for(int i = 0 ; i < str.length() ; i++){
            int len=0;
            if(str.charAt(i) == '#'){
                i++;
                while( str.charAt(i) != '#')
                {
                    len = len * 10 + str.charAt(i) - '0';
                    i++;
                }
            }
            i++;

            StringBuilder k = new StringBuilder();
            for(int j = 0 ; j< len ; j++)
            {
                k.append(str.charAt(i+j));
            }
            i+=len - 1;


            //System.out.println(i);

            res.add(k.toString());
        }

        return res;

    }
}
