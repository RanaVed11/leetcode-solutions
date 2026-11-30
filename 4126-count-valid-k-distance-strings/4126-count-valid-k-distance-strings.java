class Solution {
    public int countValidStrings(int n, int k) {
       long MOD = 1_000_000_007;
        int c = Math.min(n, k);

        long ans = power(26, c, MOD)*power(25, n-c, MOD)%MOD;
        return (int)ans;
        
    }
    private long power(long base, long exp, long mod){
        long result = 1;
        while(exp>0){
            if(exp%2==1){
                result = result*base % mod;
            }
            base = base*base%mod;
            exp /=2;
        }
        return result;
    }
}