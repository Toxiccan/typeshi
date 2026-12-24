class Solution(object):
    def partition(self, s):
        ans = []
        path = []
        self.recursion(s,0,path,ans)
        return ans
    
    def recursion(self,s,index,path,ans):
        if index == len(s):
            ans.append(path[:])
            return 
        for i in range(index,len(s)):
            substring = s[index:i + 1]
            if substring == substring[::-1]:
                path.append(substring)
                self.recursion(s,i + 1,path,ans)
                path.pop()
            

        