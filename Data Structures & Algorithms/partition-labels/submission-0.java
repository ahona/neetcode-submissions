class Solution {
    public List<Integer> partitionLabels(String s) {

        int[] last = new int[26];
        List<Integer> result = new ArrayList<>();

        //last occurences
        for(int i=0; i<s.length(); i++){
            last[s.charAt(i) - 'a'] = i;
        }

        int start=0, end=0;
        for(int i=0; i<s.length(); i++){

            end = Math.max(end, last[s.charAt(i)-'a']);

            if(i==end){
                int len = end-start+1;
                result.add(len);
                start=i+1;
            }
        }
        return result; 

    }
}
