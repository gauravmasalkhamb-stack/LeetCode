class Solution {
    public boolean isPalindrome(int x)
    {
      int og=x;
    int ld=0;
    int rn=0;
      while(x>0)
      {
        ld=x%10;
        x=x/10;
        rn=rn*10+ld;
      }
      return og==rn;
    } 
    
    } 
