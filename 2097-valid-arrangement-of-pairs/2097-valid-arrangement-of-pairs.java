import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> outMinusIn = new HashMap<>();

        // 1. Build the directed graph and track net degrees (out-degree - in-degree)
        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).addLast(v);
            outMinusIn.put(u, outMinusIn.getOrDefault(u, 0) + 1);
            outMinusIn.put(v, outMinusIn.getOrDefault(v, 0) - 1);
        }

        // 2. Find the starting node:
        // If a node has (out-degree - in-degree == 1), it MUST be the start node.
        // Otherwise, the graph is an Eulerian circuit and any node can be the start.
        int startNode = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : outMinusIn.entrySet()) {
            if (entry.getValue() == 1) {
                startNode = entry.getKey();
                break;
            }
        }

        // 3. Hierholzer's Algorithm (iterative DFS to avoid stack overflow for N = 10^5)
        List<Integer> path = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(startNode);

        while (!stack.isEmpty()) {
            int curr = stack.peek();
            Deque<Integer> neighbors = adj.get(curr);
            if (neighbors != null && !neighbors.isEmpty()) {
                stack.push(neighbors.pollLast());
            } else {
                path.add(stack.pop());
            }
        }

        // 4. Reverse the post-order node list and construct the pairs
        Collections.reverse(path);
        int[][] result = new int[pairs.length][2];
        for (int i = 0; i < pairs.length; i++) {
            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }

        return result;
    }
}