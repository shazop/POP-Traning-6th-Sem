class Solution:
    def isSameAfterReversals(self, num: int) -> bool:
        s = str(num)
        rev = str(int(s[::-1]))
        rev1=rev[::-1]
        if(s==rev1):
            return True
        elif(s[::-1]=="0"):
            return False
        else:
            return False