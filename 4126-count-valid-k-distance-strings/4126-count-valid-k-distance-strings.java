class Solution {
    public int countValidStrings(int n, int k) {
        long ans = 1;
        long val = 1000000007L;

        int x = Math.min(n,k);
        int y  = Math.max(0 , n-k);

        for(int i = 0; i<x ; i++){
            ans = (ans * 26) % val; 
        }
        for(int i = 0; i<y ; i++){
            ans = (ans * 25) % val; 
        }
        return (int) ans;
    }
}