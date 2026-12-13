class Solution {

    public String encode(List<String> strs) {
        int L = strs.size();
        String encodedStr=new String();
        for(int i=0;i<L;i++){
            encodedStr += (strs.get(i).length());
            encodedStr += ("#");
            encodedStr += (strs.get(i));
        }
        System.out.println(encodedStr);
        return encodedStr;
    }

    public List<String> decode(String str) {
        int L = str.length();
        List<String> ans = new ArrayList<>();
        int i=0,j=0;
        while(i<L){
            while(str.charAt(j)!='#'){
                j++;
            }
            int n = Integer.parseInt(str.substring(i,j));
            ans.add(str.substring(j+1,j+1+n));
            i=j+1+n;
            j=i;
        }
        return ans;
    }
}
