import java.io.*;
import java.util.*;

public class Main {
    static class Node implements Comparable<Node> {
        int number;
        int distance;
        public Node(int number, int distance){
            this.number = number;
            this.distance = distance;
        }

        @Override
        public int compareTo(Node o) {
            return this.distance - o.distance;
        }
    }
    static int V, E, K;
    static HashMap<Integer, Integer>[] distances;
    static int[] minimumDistances;
    static boolean[] visited;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());
        V = Integer.parseInt(st.nextToken());   // 정점의 개수
        E = Integer.parseInt(st.nextToken());   // 간선의 개수
        K = Integer.parseInt(br.readLine());    // 시작점
        distances = new HashMap[V+1];
        for(int i=1; i<=V; i++) {
        	distances[i] = new HashMap<>();
        }
        for(int i=0; i<E; i++){
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());
            HashMap<Integer, Integer> hm = distances[u];
            if(hm.containsKey(v)) {
            	hm.put(v, Math.min(hm.get(v), w));
            } else {
            	hm.put(v, w);
            }
        }
        minimumDistances = new int[V+1];
        visited = new boolean[V+1];
        Arrays.fill(minimumDistances, Integer.MAX_VALUE);
        dijkstra(K);
        for(int i=1; i<=V; i++){
            if(minimumDistances[i] == Integer.MAX_VALUE){
                bw.write("INF\n");
            } else {
                bw.write(minimumDistances[i] + "\n");
            }
        }
        bw.flush();
    }
    public static void dijkstra(int start){
        visited[start] = true;
        minimumDistances[start] = 0;
        PriorityQueue<Node> pq = new PriorityQueue<>();
        Node node = new Node(start, 0);
        pq.offer(node);
        while(!pq.isEmpty()) {
            node = pq.poll();
            int cn = node.number;
            int cd = node.distance;
            visited[cn] = true;
            for(int nn : distances[cn].keySet()) {
            	int nd = distances[cn].get(nn);
            	if(!visited[nn]) {
            		if(minimumDistances[nn] > cd + nd) {
            			minimumDistances[nn] = cd + nd;
            			pq.offer(new Node(nn, cd + nd));
            		}
            	}
            }
        }
    }
}
