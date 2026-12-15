class Solution {
    public int numPrimeArrangements(int n) {
        long mod = 1000000007;
        int primeCount = 0;

        for (int i = 2; i <= n; i++) {
            boolean isPrime = true;

            for (int j = 2; j * j <= i; j++) {
                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                primeCount++;
            }
        }

        int nonPrimeCount = n - primeCount;

        long primeFact = 1;
        long nonPrimeFact = 1;

        for (int i = 2; i <= primeCount; i++) {
            primeFact = (primeFact * i) % mod;
        }

        for (int i = 2; i <= nonPrimeCount; i++) {
            nonPrimeFact = (nonPrimeFact * i) % mod;
        }

        return (int) ((primeFact * nonPrimeFact) % mod);
    }
}
