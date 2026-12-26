class Solution(object):
    def maxDepth(self, s):
        maxdepth = 0
        depth = 0
        for ch in s:
            if ch == '(':
                depth += 1
            elif ch == ')':
                maxdepth = max(depth,maxdepth)
                depth -= 1
            else:
                continue
        return maxdepth
            


        