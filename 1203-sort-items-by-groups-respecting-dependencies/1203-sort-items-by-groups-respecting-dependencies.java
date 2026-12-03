
import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        Set<Long> edges = new HashSet<>();

        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {
                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

                if (group[prev] != group[i]) {
                    long key = (long) group[prev] * m + group[i];

                    if (edges.add(key)) {
                        groupGraph.get(group[prev]).add(group[i]);
                        groupIndegree[group[i]]++;
                    }
                }
            }
        }

        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree);

        if (groupOrder.size() != m) {
            return new int[0];
        }

        List<List<Integer>> itemsByGroup = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            itemsByGroup.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            itemsByGroup.get(group[i]).add(i);
        }

        int[] result = new int[n];
        int index = 0;

        for (int g : groupOrder) {
            List<Integer> items = itemsByGroup.get(g);

            Queue<Integer> queue = new LinkedList<>();
            int[] degree = new int[n];

            for (int item : items) {
                for (int prev : beforeItems.get(item)) {
                    if (group[prev] == g) {
                        degree[item]++;
                    }
                }

                if (degree[item] == 0) {
                    queue.offer(item);
                }
            }

            int count = 0;

            while (!queue.isEmpty()) {
                int item = queue.poll();
                result[index++] = item;
                count++;

                for (int next : itemGraph.get(item)) {
                    if (group[next] == g) {
                        degree[next]--;

                        if (degree[next] == 0) {
                            queue.offer(next);
                        }
                    }
                }
            }

            if (count != items.size()) {
                return new int[0];
            }
        }

        return result;
    }

    private List<Integer> topoSort(List<List<Integer>> graph, int[] indegree) {
        Queue<Integer> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();
        int[] degree = indegree.clone();

        for (int i = 0; i < degree.length; i++) {
            if (degree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int node = queue.poll();
            result.add(node);

            for (int next : graph.get(node)) {
                degree[next]--;

                if (degree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return result;
    }
}
