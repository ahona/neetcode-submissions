class Solution {

    public String encode(List<String> strs) {

        StringBuilder s = new StringBuilder();
        strs.forEach(a -> {
          s.append(a.length()).append('#').append(a);
        });
        return s.toString();
    }

    public List<String> decode(String str) {

    int start = 0, end =0;
        List<String> sList = new ArrayList<>();

        while(start < str.length()){
            if(str.charAt(start) == '#'){
                int len = Integer.parseInt(str.substring(end, start));
                String newS = str.substring(start+1, start+len+1);
                start = start+len+1;
                end =start;
                sList.add(newS);
            }else {
                start++;
            }
    }
    return sList;
}

}
