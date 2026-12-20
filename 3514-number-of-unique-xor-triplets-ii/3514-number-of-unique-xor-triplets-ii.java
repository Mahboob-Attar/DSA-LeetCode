class Solution {
    public int uniqueXorTriplets(int[] nums) {
        int n = nums.length;

        boolean[] pair = new boolean[2048];
        boolean[] triplet = new boolean[2048];

        for (int a : nums) {
            for (int b : nums) {
                pair[a ^ b] = true;
            }
        }

        for (int i = 0; i < 2048; i++) {
            if (pair[i]) {
                for (int x : nums) {
                    triplet[i ^ x] = true;
                }
            }
        }

        int ans = 0;

        for (boolean value : triplet) {
            if (value) {
                ans++;
            }
        }

        return ans;
    }
}
