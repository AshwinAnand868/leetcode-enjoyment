class Solution {

    static final long MOD = 1_000_000_007;

    private long fastPow(long x, long n) {
        if (n == 0) return 1;

        long ans = fastPow(x, n / 2);

        if (n % 2 == 0) {
            return (ans * ans) % MOD;
        } else {
            return (((ans * ans) % MOD) * x) % MOD;
        }
    }

    public int countGoodNumbers(long n) {

        long evenPower = (n + 1) / 2;
        long oddPower = n / 2;

        long evenWays = fastPow(5, evenPower);
        long oddWays = fastPow(4, oddPower);

        return (int) ((evenWays * oddWays) % MOD);
    }
}