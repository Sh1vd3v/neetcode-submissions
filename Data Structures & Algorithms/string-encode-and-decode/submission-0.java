class Solution {

    public String encode(List<String> strs) {
        StringBuilder str = new StringBuilder();

        for(String s : strs){
            str.append(s.length());
            str.append('#');
            str.append(s);
        }
        System.out.println(str);
        return str.toString();


    }

    public List<String> decode(String str) {

        List<String> ans = new ArrayList<>();
        char[] chr = str.toCharArray();
        for(int i = 0 ; i < chr.length ; i++){
            int len = 0 ;
            StringBuilder s = new StringBuilder();

            while(chr[i] != '#'){
                len = len*10 + chr[i] - '0';
                i++;
            }
            i++;
            for(int j = 0 ; j < len; j++){
                s.append(chr[i]);
                i++;
            }
            i--;
            System.out.println(i);

            System.out.println(s.toString());
            ans.add(s.toString());
        }

        return ans;
    }
}
