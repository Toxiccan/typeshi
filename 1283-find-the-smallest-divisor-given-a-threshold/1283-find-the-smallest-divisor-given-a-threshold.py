class Solution(object):
    def smallestDivisor(self, nums, threshold):
        low = 1
        high = max(nums)
        ans = 0
        while low <= high:
            mid = low + (high - low) // 2
            sum = 0
            for i in range(len(nums)):
                div = (nums[i] + mid - 1) // mid
                sum += div
            if sum > threshold:
                low = mid + 1
            else:
                ans = mid
                high = mid - 1
        return ans





        