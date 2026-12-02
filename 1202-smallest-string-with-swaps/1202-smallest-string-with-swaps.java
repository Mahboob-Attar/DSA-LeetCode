class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        int[] parent = new int[n];
        int[] size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        for (List<Integer> pair : pairs) {
            union(parent, size, pair.get(0), pair.get(1));
        }

        Map<Integer, List<Character>> groups = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(parent, i);
            groups.computeIfAbsent(root, key -> new ArrayList<>())
                  .add(s.charAt(i));
        }

        // Sort characters in every connected component
        for (List<Character> chars : groups.values()) {
            Collections.sort(chars);
        }

        Map<Integer, Integer> positions = new HashMap<>();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int root = find(parent, i);
            int index = positions.getOrDefault(root, 0);

            result.append(groups.get(root).get(index));
            positions.put(root, index + 1);
        }

        return result.toString();
    }

    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }

    private void union(int[] parent, int[] size, int a, int b) {
        int rootA = find(parent, a);
        int rootB = find(parent, b);

        if (rootA == rootB) return;

        if (size[rootA] < size[rootB]) {
            parent[rootA] = rootB;
            size[rootB] += size[rootA];
        } else {
            parent[rootB] = rootA;
            size[rootA] += size[rootB];
        }
    }
}
