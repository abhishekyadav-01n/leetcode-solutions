class Solution:
    def fourSum(self, nums: list[int], target: int) -> list[list[int]]:
        nums.sort()
        n = len(nums)
        ans = []

        for i in range(n-3):
            if(i>0 and nums[i] == nums[i-1]):
                continue
            
            j = i+1
            for j in range(i+1 ,n-2):
                if(j != i+1 and nums[j] == nums[j-1]):
                    continue
                
                k = j+1
                l = n-1


                while(k < l):
                    sum = nums[i]+nums[j]+nums[k]+nums[l]

                    if sum == target:
                        ans.append([nums[i],nums[j],nums[k],nums[l]])

                        k += 1
                        l -= 1

                        while(k<l and nums[k] == nums[k-1]):
                            k += 1
                        while(k<l and nums[l] == nums[l+1]):
                            l -= 1
                    elif sum < target:
                        k += 1
                    else:
                        l -= 1

        return ans
