class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        List<Integer> ans = new ArrayList<>();

        int min = nums[0];
        int max = nums[0];

        for (int num : nums) {
            min = Math.min(min, num);
            max = Math.max(max, num);
        }

        boolean[] seen = new boolean[max - min + 1];

        for (int num : nums) {
            seen[num - min] = true;
        }

        for (int i = 0; i < seen.length; i++) {
            if (!seen[i]) {
                ans.add(min + i);
            }
        }

        return ans;
    }
}