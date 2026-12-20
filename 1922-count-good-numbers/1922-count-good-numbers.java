class Solution {
    long modulo = 1000000007;
    public int countGoodNumbers(long n)
    {
        long ec = (n + 1) / 2;
        long oc = n / 2;
        long evenways = power(5,ec);
        long oddways = power(4,oc);
        return (int) ((evenways * oddways) % modulo);
    }
    public long power(long base,long exp)
    {
        if(exp == 0)
        {
            return 1;
        }
        long half = power(base,exp/2);
        if(exp % 2 == 0)
        {
            return (half * half) % modulo;
        }
        return (half * half * base) % modulo;
    } 
}