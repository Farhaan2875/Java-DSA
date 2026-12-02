package graphs;
import java.util.*;

import queue.solution;
public class dijkstras {
    static class Edge{
        int src;
        int dest;
        int wt;
        public Edge(int s, int d, int w){ //unweighted graph
            this.src = s;
            this.dest = d;
            this.wt = w;
        }
    }
    static class Pair implements Comparable<Pair>{ // will stores each node and its shortes path 
        int n;
        int path;
        public Pair(int n, int path) {
            this.n = n;
            this.path = path; // stores path value of the nodes in current state (and dist[] stores the shortest path)
        }
        @Override
        public int compareTo(Pair p2) {
            return this.path - p2.path; // (shorter path at top)
        }
    }
    public static void djk(ArrayList<Edge>[] graph, int src) { // tc is O (V + ElogV) with pq and without pq : O(V^2)
        int[] dist = new int[graph.length]; // dist[i] == from src to i
        for(int i=0;i<graph.length;i++) { // initilaising all distances to inf except src (dist == 0)
            if(i != src) {
                dist[i] = Integer.MAX_VALUE;
            }
        }
        boolean[] vis = new boolean[graph.length];
        PriorityQueue<Pair> pq = new PriorityQueue<>();

        pq.add(new Pair(src, 0));
        while(!pq.isEmpty()) {
            Pair curr = pq.remove();
            if(!vis[curr.n]) {
                vis[curr.n] = true;

                for(int i=0;i<graph[curr.n].size();i++) {
                    Edge e = graph[curr.n].get(i);
                    int u = e.src;
                    int v = e.dest;
                    int wt = e.wt;

                    if(dist[u] + wt < dist[v]) {
                        dist[v] = dist[u] + wt;
                        pq.add(new Pair(v, dist[v]));
                    }
                }
            }
        }
        // all shortest dist from src to verticees
        for(int i=0;i<dist.length;i++) {
            System.out.println("shortest dist from " + src + " to " + "i : " + dist[i]);
        }
    }
    public static void main(String[] args) {
        
    }
}
