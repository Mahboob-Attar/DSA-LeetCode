class Solution {
    Map<Integer, Deque<Integer>> graph = new HashMap<>();
    List<int[]> result = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] pair : pairs) {
            int from = pair[0];
            int to = pair[1];

            graph.computeIfAbsent(from, k -> new ArrayDeque<>()).add(to);

            degree.put(from, degree.getOrDefault(from, 0) + 1);
            degree.put(to, degree.getOrDefault(to, 0) - 1);
        }

        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        dfs(start);

        Collections.reverse(result);

        return result.toArray(new int[result.size()][]);
    }

    private void dfs(int node) {

        Deque<Integer> neighbors = graph.get(node);

        while (neighbors != null && !neighbors.isEmpty()) {

            int next = neighbors.pollFirst();

            dfs(next);
            result.add(new int[]{node, next});
        }
    }
}
