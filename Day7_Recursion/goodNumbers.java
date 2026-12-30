class Solution {
    public int countGoodNumbers(long n) {
        long mod = 1000000007;
        long even = (n + 1) / 2;
        long odd = n / 2;
        long ans = (pow(5, even, mod) * pow(4, odd, mod)) % mod;
        return (int) ans;
    }
    public long pow(long x, long n, long mod) {
        long ans = 1;
        while (n > 0) {
            if (n % 2 == 1) {
                ans = (ans * x) % mod;
            }
            x = (x * x) % mod;
            n /= 2;
        }
        return ans;
    }
}