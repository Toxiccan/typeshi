class Solution(object):
    def minEatingSpeed(self, piles, h):
        low = 1
        high = max(piles)
        ans = high 
        while low <= high:
            mid = low + (high - low) // 2
            total = 0
            for pile in piles:
                hours = (pile + mid - 1) // mid
                total += hours
            if total > h:
                low = mid + 1
            else:
                ans = mid
                high = mid - 1
        return ans


        