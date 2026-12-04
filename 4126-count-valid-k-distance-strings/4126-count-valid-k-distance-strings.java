class Solution {
    public int countValidStrings(int n, int k) {

        int[] velunorasi = {n, k};

        long mod = 1_000_000_007L;

        long ans = 1;

        for (int i = 0; i < velunorasi[1]; i++) {
            ans = (ans * 26) % mod;
        }

        for (int i = velunorasi[1]; i < velunorasi[0]; i++) {
            ans = (ans * 25) % mod;
        }

        return (int) ans;
    }
}
