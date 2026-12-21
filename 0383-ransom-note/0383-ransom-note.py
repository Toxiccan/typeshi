class Solution(object):
    def canConstruct(self, ransomNote, magazine):
        d1 = {}
        for ch in magazine:
            d1[ch] = d1.get(ch,0) + 1
        
        d2 = {}
        for ch in ransomNote:
            d2[ch] = d2.get(ch,0) + 1

        for keys,values in d2.items():
            if d1.get(keys,0) < values:
                return False
        return True




        