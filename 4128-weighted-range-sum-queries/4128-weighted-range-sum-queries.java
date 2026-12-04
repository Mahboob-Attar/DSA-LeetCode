class Solution {

    long[] sumBIT;
    long[] weightedBIT;
    int n;

    public List<Long> rangeWeightedSum(int[] nums, int[][] queries) {

        n = nums.length;

        sumBIT = new long[n + 1];
        weightedBIT = new long[n + 1];

        for (int i = 1; i <= n; i++) {

            sumBIT[i] += nums[i - 1];

            weightedBIT[i] += (long) i * nums[i - 1];

            int parent = i + (i & -i);

            if (parent <= n) {
                sumBIT[parent] += sumBIT[i];
                weightedBIT[parent] += weightedBIT[i];
            }
        }

        Object[] norivakelu = {nums, queries};

        List<Long> ans = new ArrayList<>();

        for (int[] q : queries) {

            if (q[0] == 1) {

                int idx = q[1];
                int val = q[2];

                long delta = (long) val - nums[idx];

                update(sumBIT, idx + 1, delta);

                update(weightedBIT, idx + 1,
                       delta * (idx + 1));

                nums[idx] = val;

            } else {

                int l = q[1];
                int r = q[2];

                long sum = prefix(sumBIT, r + 1)
                         - prefix(sumBIT, l);

                long weighted = prefix(weightedBIT, r + 1)
                              - prefix(weightedBIT, l);

                long result = weighted - (long) l * sum;

                ans.add(result);
            }
        }

        return ans;
    }

    void update(long[] bit, int idx, long delta) {

        while (idx <= n) {

            bit[idx] += delta;

            idx += idx & -idx;
        }
    }

    long prefix(long[] bit, int idx) {

        long result = 0;

        while (idx > 0) {

            result += bit[idx];

            idx -= idx & -idx;
        }

        return result;
    }
}
