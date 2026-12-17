class Solution {

    public String encode(List<String> strs) {
        StringBuilder str = new StringBuilder();
        for(String s : strs){
            int len = s.length();
            str.append(len).append("#").append(s);
        }
        return new String(str);

    }

    public List<String> decode(String str) {
        List<String> list = new ArrayList<>();
        int i =0;
        while(i < str.length()){
            int j = str.indexOf('#', i);
            int len = Integer.parseInt(str.substring(i,j));
            String s = str.substring(j+1, j+1+len);
            list.add(s);
            i = j+1+len;
        }
        return list;

    }
}
