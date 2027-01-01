import java.util.*;
import java.io.*;

public class Main {
	static int N, K;
	static String[] S;
	static boolean[] visited;
	static int answer;
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		N = Integer.parseInt(br.readLine());
		S = new String[N];
		for(int i=0; i<N; i++) {
			S[i] = br.readLine();
		}
		K = Integer.parseInt(br.readLine());
		visited = new boolean[N];
		answer = 0;
		int[] result = new int[N];
		permutation(result, 0);
		bw.write(answer + "\n");
		bw.flush();
	}
	public static void permutation(int[] result, int depth) {
		if(depth == N) {
			String str = makeString(result);
			if(check(str)) {
				answer++;
			}
			return;
		}
		for(int i=0; i<N; i++) {
			if(!visited[i]) {
				visited[i] = true;
				result[depth] = i;
				permutation(result, depth + 1);
				visited[i] = false;
			}
		}
	}
	public static String makeString(int[] result) {
		StringBuilder sb = new StringBuilder();
		for(int i=0; i<N; i++) {
			sb.append(S[result[i]]);
		}
		return sb.toString();
	}
	public static boolean check(String str) {
		int l = str.length();
		int count = 0;
		for(int d=0; d<l; d++) {
			boolean flag = true;
			for(int i=0; i<l; i++) {
				if(str.charAt(i) != str.charAt((d + i) % l)) {
					flag = false;
					break;
				}
			}
			if(flag) {
				count++;
			}
		}
		return count == K;
	}
}
