import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[] sortItems(
            int n,
            int m,
            int[] group,
            List<List<Integer>> beforeItems
    ) {
        int[] groups = group.clone();
        for (int i = 0; i < n; i++) {
            if (groups[i] == -1) {
                groups[i] = m++;
            }
        }
        List<Integer>[] itemGraph = new List[n];
        List<Integer>[] groupGraph = new List[m];
        List<Integer>[] itemsByGroup = new List[m];
        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }
        for (int i = 0; i < m; i++) {
            groupGraph[i] = new ArrayList<>();
            itemsByGroup[i] = new ArrayList<>();
        }
        int[] itemDegree = new int[n];
        int[] groupDegree = new int[m];
        for (int item = 0; item < n; item++) {
            for (int previous : beforeItems.get(item)) {
                itemGraph[previous].add(item);
                itemDegree[item]++;
                int fromGroup = groups[previous];
                int toGroup = groups[item];
                if (fromGroup != toGroup) {
                    groupGraph[fromGroup].add(toGroup);
                    groupDegree[toGroup]++;
                }
            }
        }
        int[] itemOrder = topologicalSort(itemGraph, itemDegree);
        int[] groupOrder = topologicalSort(groupGraph, groupDegree);
        if (itemOrder.length != n || groupOrder.length != m) {
            return new int[0];
        }
        for (int item : itemOrder) {
            itemsByGroup[groups[item]].add(item);
        }
        int[] result = new int[n];
        int index = 0;
        for (int currentGroup : groupOrder) {
            for (int item : itemsByGroup[currentGroup]) {
                result[index++] = item;
            }
        }
        return result;
    }
    private int[] topologicalSort(
            List<Integer>[] graph,
            int[] degree
    ) {
        int[] queue = new int[graph.length];
        int head = 0;
        int tail = 0;
        for (int i = 0; i < degree.length; i++) {
            if (degree[i] == 0) {
                queue[tail++] = i;
            }
        }
        while (head < tail) {
            int vertex = queue[head++];
            for (int next : graph[vertex]) {
                if (--degree[next] == 0) {
                    queue[tail++] = next;
                }
            }
        }
        return tail == graph.length ? queue : new int[0];
    }
}