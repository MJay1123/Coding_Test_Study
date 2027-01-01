import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		int N = Integer.parseInt(br.readLine());
		int[] map = new int[N];
		StringTokenizer st = new StringTokenizer(br.readLine());
		for(int i=0; i<N; i++) {
			map[i] = Integer.parseInt(st.nextToken());
		}
		int answer = 0;
		int honey = 0;
		for(int i=2; i<N; i++) {
			honey += 2 * map[i];
		}
		answer = honey;
		for(int i=2; i<N-1; i++) {
			honey += map[i-1];
			honey -= 2 * map[i];
			answer = Math.max(answer, honey);
		}
		honey = 0;
		for(int i=N-3; i>=0; i--) {
			honey += 2 * map[i];
		}
		answer = Math.max(answer, honey);
		for(int i=N-3; i>=1; i--) {
			honey += map[i+1];
			honey -= 2 * map[i];
			answer = Math.max(answer, honey);
		}
		if(N == 3) {
			answer = Math.max(answer, map[1] * 2);
		}
		bw.write(answer + "\n");
		bw.flush();
	}
}