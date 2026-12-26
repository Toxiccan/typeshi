class Solution(object):
    def removeOuterParentheses(self, s):
        ans = ""
        depth = 0
        for ch in s:
            if ch == '(':
                if depth != 0:
                    ans = ans + ch
                depth += 1
            else:
                depth -= 1
                if depth != 0:
                    ans = ans + ch
        return ans