Steps-
1. Take the current node.
2. Visit every neighbour.
3. Calculate:
newDist = currDist + edgeWeight
4. Compare it with the neighbour's existing distance.
5. If newDist < dist[neighbor], update it and push the neighbour into the PriorityQueue.

    
import java.util.*;

public class Main {

    static class Pair {
        int node;
        int dist;

        Pair(int node, int dist) {
            this.node = node;
            this.dist = dist;
        }
    }

    static int[] dijkstra(int V, ArrayList<ArrayList<Pair>> adj, int src) {

        int[] dist = new int[V];

        Arrays.fill(dist, Integer.MAX_VALUE);

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a, b) -> a.dist - b.dist
        );

        dist[src] = 0;
        pq.add(new Pair(src, 0));

        while (!pq.isEmpty()) {

            Pair curr = pq.poll();

            int node = curr.node;
            int currDist = curr.dist;

            // Ignore outdated entries
            if (currDist > dist[node]) {
                continue;
            }

            for (Pair neighbor : adj.get(node)) {

                int newDist = currDist + neighbor.dist;

                if (newDist < dist[neighbor.node]) {

                    dist[neighbor.node] = newDist;

                    pq.add(new Pair(neighbor.node, newDist));
                }
            }
        }

        return dist;
    }

    public static void main(String[] args) {

        int V = 4;

        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Undirected weighted edges
        adj.get(0).add(new Pair(1, 4));
        adj.get(1).add(new Pair(0, 4));

        adj.get(0).add(new Pair(2, 1));
        adj.get(2).add(new Pair(0, 1));

        adj.get(2).add(new Pair(1, 2));
        adj.get(1).add(new Pair(2, 2));

        adj.get(1).add(new Pair(3, 1));
        adj.get(3).add(new Pair(1, 1));

        adj.get(2).add(new Pair(3, 5));
        adj.get(3).add(new Pair(2, 5));

        int[] ans = dijkstra(V, adj, 0);

        System.out.println(Arrays.toString(ans));
    }
}
