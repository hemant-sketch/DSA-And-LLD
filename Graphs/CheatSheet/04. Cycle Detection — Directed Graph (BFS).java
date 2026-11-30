public class Main {

    static boolean isCyclic(int V, ArrayList<ArrayList<Integer>> adj) {

        int[] indegree = new int[V];

        // Calculate indegree
        for (int i = 0; i < V; i++) {
            for (int neighbor : adj.get(i)) {
                indegree[neighbor]++;
            }
        }

        int[] topo = new int[V];

        int push = 0;
        int pop = 0;

        // Insert nodes with indegree 0
        for (int i = 0; i < V; i++) {
            if (indegree[i] == 0) {
                topo[push++] = i;
            }
        }

        while (pop < push) {
            int node = topo[pop++];

            for (int neighbor : adj.get(node)) {
                indegree[neighbor]--;
                if (indegree[neighbor] == 0) {
                    topo[push++] = neighbor;
                }
            }
        }

        return push != V;
    }
}
