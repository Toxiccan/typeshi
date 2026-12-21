class Solution(object):
    def isAnagram(self, s, t):
        dict = {}
        for ch in s:
            if ch in dict:
                dict[ch] += 1
            else:
                dict[ch] = 1
        
        for ch in t:
            if ch in dict:
                dict[ch] -= 1
            else:
                return False

        for key,value in dict.items():
            if value != 0:
                return False
        
        return True


        