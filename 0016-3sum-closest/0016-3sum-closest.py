class Solution:
    def threeSumClosest(self, nums: list[int], target: int) -> int:
        nums.sort()

        n = len(nums)
        closest = nums[0] + nums[1] + nums[2]

        for i in range(n-2):
            if(i > 0 and nums[i] == nums[i-1]):
                continue
            
            j = i+1
            k = n-1

            while(j<k):
                sum = nums[i] + nums[j] + nums[k]

                if(sum == target):
                    return sum
                
                if abs(sum-target) < abs(closest-target):
                    closest = sum
                
                if(sum < target):
                    j += 1
                else:
                    k -= 1
        
        return closest

            