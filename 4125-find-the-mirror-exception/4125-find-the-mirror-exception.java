class Solution {
    public int findMirrorException(int[] nums) {
        Set<Integer> set = new HashSet<>();

        for(int num : nums){
            set.add(num);
        }
        int ans = 0;

        for(int i = 0; i<nums.length ; i++){
            int a = nums[i];
            int rev = 0;
            while(a != 0){
                int rem = a % 10;
                rev = rev * 10 + rem;
                a /= 10;
            }
            if(!set.contains(rev)){
                return nums[i];
            }
        }
        return -1;
    }
}