class Solution {

    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Step 1: Give every ungrouped item a separate group
        int groupCount = m;

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupCount++;
            }
        }

        // Step 2: Store items belonging to each group
        List<List<Integer>> groupItems = new ArrayList<>();

        for (int i = 0; i < groupCount; i++) {
            groupItems.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            groupItems.get(group[i]).add(i);
        }

        // Step 3: Create two graphs
        List<Integer>[] groupGraph = new ArrayList[groupCount];
        List<Integer>[] itemGraph = new ArrayList[n];

        for (int i = 0; i < groupCount; i++) {
            groupGraph[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }

        int[] groupIndegree = new int[groupCount];
        int[] itemIndegree = new int[n];

        // Step 4: Build dependency graphs
        for (int item = 0; item < n; item++) {

            for (int previous : beforeItems.get(item)) {

                if (group[previous] == group[item]) {

                    // Same group: create item dependency
                    itemGraph[previous].add(item);
                    itemIndegree[item]++;

                } else {

                    // Different groups: create group dependency
                    groupGraph[group[previous]].add(group[item]);
                    groupIndegree[group[item]]++;
                }
            }
        }

        // Step 5: Sort groups using topological sorting
        List<Integer> sortedGroups =
            topologicalSort(groupGraph, groupIndegree, groupCount);

        if (sortedGroups.size() != groupCount) {
            return new int[0];
        }

        // Step 6: Sort items inside each group
        int[] answer = new int[n];
        int index = 0;

        for (int currentGroup : sortedGroups) {

            List<Integer> sortedItems = topologicalSort(
                itemGraph,
                itemIndegree,
                groupItems.get(currentGroup)
            );

            // Cycle detected inside a group
            if (sortedItems.size() != groupItems.get(currentGroup).size()) {
                return new int[0];
            }

            for (int item : sortedItems) {
                answer[index++] = item;
            }
        }

        return answer;
    }

    // Topological sort for all nodes
    private List<Integer> topologicalSort(
        List<Integer>[] graph,
        int[] indegree,
        int totalNodes
    ) {

        List<Integer> nodes = new ArrayList<>();

        for (int i = 0; i < totalNodes; i++) {
            nodes.add(i);
        }

        return topologicalSort(graph, indegree, nodes);
    }

    // Kahn's Algorithm (BFS)
    private List<Integer> topologicalSort(
        List<Integer>[] graph,
        int[] indegree,
        List<Integer> nodes
    ) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        // Add nodes with zero indegree
        for (int node : nodes) {
            if (indegree[node] == 0) {
                queue.offer(node);
            }
        }

        while (!queue.isEmpty()) {

            int current = queue.poll();
            result.add(current);

            for (int next : graph[current]) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return result;
    }
}
