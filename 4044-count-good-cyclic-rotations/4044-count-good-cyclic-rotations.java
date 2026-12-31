class Solution {
    public int countGoodRotations(int[] nums) {
        int n = nums.length;
        long sum1 = 0;
        long sum2 = 0;
        int ans = 0;

        for(int i = 0; i<n/2 ; i++){
            sum1 += nums[i];
        }
        for(int i = n-1; i>=n/2 ; i--){
            sum2 += nums[i];
        }
        int x = 0;
        int a1 = 0;
        int a2 = n/2;
        while(x != n){
            if(sum1 > sum2) ans++;
            sum1 += nums[(a2 % n)];
            sum1 -= nums[a1];
            sum2 += nums[a1];
            sum2 -= nums[a2 % n];
            a1++;
            a2++;
            x++;
        }
        return ans;
    }
}