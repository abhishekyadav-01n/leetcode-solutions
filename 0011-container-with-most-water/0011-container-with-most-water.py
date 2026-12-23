class Solution:
    def maxArea(self, height: list[int]) -> int:
        ans = 0

        i = 0
        j = len(height)-1

        while(i < j):
            width = j - i
            length = min(height[i] , height[j])

            area = length*width

            ans = max(area , ans)

            if(height[i] > height[j]):
                j -= 1
            else:
                i += 1

        return ans