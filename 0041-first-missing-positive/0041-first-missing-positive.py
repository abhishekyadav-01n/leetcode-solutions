class Solution:
    def firstMissingPositive(self, nums: list[int]) -> int:
        n = len(nums)

        for i in range(n):
            while(nums[i] > 0 and nums[i] <= n and nums[nums[i]-1] != nums[i]):
                correctIdx = nums[i]-1

                temp = nums[i]
                nums[i] = nums[correctIdx]
                nums[correctIdx] = temp
        
        for i in range(n):
            if(nums[i] != i+1):
                return i+1
        
        return n+1