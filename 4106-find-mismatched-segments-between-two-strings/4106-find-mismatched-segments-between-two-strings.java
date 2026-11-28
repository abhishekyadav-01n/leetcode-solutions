class Solution {
    public List<List<String>> findMismatchedSegments(String s1, String s2) {
        List<List<String>> list = new ArrayList<>();
        List<String> idx = new ArrayList<>();

        int n = s1.length();
        StringBuilder sb1 = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        for(int i = 0; i<n ; i++){
            char ch1 = s1.charAt(i);
            char ch2 = s2.charAt(i);
            if(ch1 != ch2){
                sb1.append(ch1);
                sb2.append(ch2);
            }
            else if(sb1.length() != 0){
                idx.add(sb1.toString());
                idx.add(sb2.toString());
                list.add(idx);
                idx = new ArrayList<>();
                sb1 = new StringBuilder();
                sb2 = new StringBuilder();
            }

            if(ch1 != ch2 && i == n-1){
                idx.add(sb1.toString());
                idx.add(sb2.toString());
                list.add(idx);
                idx = new ArrayList<>();
                sb1 = new StringBuilder();
                sb2 = new StringBuilder();
            }
        }
        return list;
    }
}