class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        Arrays.sort(freq);

        int distinct = 0;
        for (int f : freq) {
            if (f > 0) distinct++;
        }

        int deletions = 0;
        int remove = Math.max(0, distinct - k);

        for (int i = 26 - distinct; i < 26 - distinct + remove; i++) {
            deletions += freq[i];
        }

        return deletions;
    }
}