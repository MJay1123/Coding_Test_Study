import java.util.*;
import java.io.*;

public class Main {
	static int N, M;
	static int[][] map;
	static boolean[][] visited;
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		StringTokenizer st = new StringTokenizer(br.readLine());
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());
		map = new int[M][N];
		for(int r=0; r<M; r++) {
			st = new StringTokenizer(br.readLine());
			for(int c=0; c<N; c++) {
				map[r][c] = Integer.parseInt(st.nextToken());				
			}
		}
		visited = new boolean[M][N];
		if(BFS(0, 0)) {
			bw.write("Yes\n");
		} else {
			bw.write("No\n");
		}
		bw.flush();
	}
	static int[][] around = {{1,0}, {0,1}};
	public static boolean BFS(int sr, int sc) {
		Queue<Integer> rQueue = new LinkedList<>();
		Queue<Integer> cQueue = new LinkedList<>();
		rQueue.offer(sr);
		cQueue.offer(sc);
		visited[sr][sc] = true;
		while(!rQueue.isEmpty()) {
			int r = rQueue.poll();
			int c = cQueue.poll();
			if(r == M-1 && c == N-1) {
				return true;
			}
			for(int i=0; i<2; i++) {
				int nr = r + around[i][0];
				int nc = c + around[i][1];
				if(checkRange(nr, nc) && !visited[nr][nc] && map[nr][nc] == 1) {
					rQueue.offer(nr);
					cQueue.offer(nc);
					visited[nr][nc] = true;
				}
			}
		}
		return false;
	}
	public static boolean checkRange(int r, int c) {
		return r >= 0 && r < M && c >= 0 && c < N;
	}
}