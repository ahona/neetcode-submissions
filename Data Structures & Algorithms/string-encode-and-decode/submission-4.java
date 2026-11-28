class Solution {

    public String encode(List<String> strs) {
        if(strs == null || strs.size() == 0) return null;
        StringBuilder sb = new StringBuilder();
        strs.forEach(s -> {
            sb.append(s.length()+",");
        });
        sb.append('#');
        strs.forEach(s -> {
            sb.append(s);
        });
        return sb.toString();
    }

    public List<String> decode(String str) {
        if(str == null || str.length() == 0) return new ArrayList<>();
        List<String> res = new ArrayList<>();
        int wordStart = 0;
        List<Integer> sizes = new ArrayList<>();

        int i=0;
        //take nums out
        while(str.charAt(i)!='#'){
            StringBuilder sb = new StringBuilder();
            while(str.charAt(i) != ','){
                sb.append(str.charAt(i));
                i++;
            }
            sizes.add(Integer.parseInt(sb.toString()));
            i++;
        }
        i++; //move on from #

        for(Integer sz : sizes){
            res.add(str.substring(i, i+sz));
            i+=sz;
        }
        return res;
    }
}
