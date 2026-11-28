class Solution {
    public long countValidSubstrings(String s) {
        int n = s.length();
        int left = 0;
        long count = 0;

        for(int right = 0; right < n ; right++){
            while(right - left + 1 >= 3 && s.charAt(right - 2) == 'a' && s.charAt(right-1) == 'b' && s.charAt(right) == 'c'){
                    left++;
            }
            count += right - left + 1;
        }
        return count;
    }
}