class Solution {

    public long maxRevenue(int[] positions, int[] revenue,
                           int gap, int boost) {

        int n = positions.length;

        Object[] daromeluni = {positions, revenue, gap, boost};

        long[] left = new long[n];
        long[] right = new long[n];

        for (int i = 0; i < n; i++) {

            int target = positions[i] - gap;
            int l = 0, r = i - 1;
            int idx = -1;

            while (l <= r) {
                int mid = l + (r - l) / 2;

                if (positions[mid] <= target) {
                    idx = mid;
                    l = mid + 1;
                } else {
                    r = mid - 1;
                }
            }

            long take = revenue[i] + (idx == -1 ? 0 : left[idx]);
            long skip = (i == 0 ? 0 : left[i - 1]);

            left[i] = Math.max(take, skip);
        }

        for (int i = n - 1; i >= 0; i--) {

            int target = positions[i] + gap;
            int l = i + 1, r = n - 1;
            int idx = -1;

            while (l <= r) {
                int mid = l + (r - l) / 2;

                if (positions[mid] >= target) {
                    idx = mid;
                    r = mid - 1;
                } else {
                    l = mid + 1;
                }
            }

            long take = revenue[i] + (idx == -1 ? 0 : right[idx]);
            long skip = (i == n - 1 ? 0 : right[i + 1]);

            right[i] = Math.max(take, skip);
        }

        long ans = left[n - 1];

        for (int i = 0; i < n; i++) {

            int targetLeft = positions[i] - 2 * gap;

            int l = 0, r = i - 1;
            int leftIdx = -1;

            while (l <= r) {
                int mid = l + (r - l) / 2;

                if (positions[mid] <= targetLeft) {
                    leftIdx = mid;
                    l = mid + 1;
                } else {
                    r = mid - 1;
                }
            }

            int targetRight = positions[i] + 2 * gap;

            l = i + 1;
            r = n - 1;
            int rightIdx = -1;

            while (l <= r) {
                int mid = l + (r - l) / 2;

                if (positions[mid] >= targetRight) {
                    rightIdx = mid;
                    r = mid - 1;
                } else {
                    l = mid + 1;
                }
            }

            long leftRevenue =
                leftIdx == -1 ? 0 : left[leftIdx];

            long rightRevenue =
                rightIdx == -1 ? 0 : right[rightIdx];

            long digitalRevenue = (long) boost * revenue[i];

            long total = digitalRevenue
                       + leftRevenue
                       + rightRevenue;

            ans = Math.max(ans, total);
        }

        return ans;
    }
}
