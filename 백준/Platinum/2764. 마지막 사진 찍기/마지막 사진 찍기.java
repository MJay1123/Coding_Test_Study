import java.util.*;
import java.io.*;

public class Main {
	static long answer;
	static int K, N;
	static int[] lines;
	static long[][][][][] dp;
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		StringBuilder sb = new StringBuilder();
		int T = Integer.parseInt(br.readLine());
		for(int tc=1; tc<=T; tc++) {
			K = Integer.parseInt(br.readLine());
			StringTokenizer st = new StringTokenizer(br.readLine());
			lines = new int[5];
			N = 0;
			for(int i=0; i<K; i++) {
				lines[i] = Integer.parseInt(st.nextToken());
				N += lines[i];
			}
			dp = new long[lines[0]+1][lines[1]+1][lines[2]+1][lines[3]+1][lines[4]+1];
			for(int i=1; i<=lines[0]; i++) {
				dp[i][0][0][0][0] = 1;
			}
			answer = getDP(lines[0], lines[1], lines[2], lines[3], lines[4]);
			sb.append(answer).append("\n");
		}
		bw.write(sb.toString());
		bw.flush();
	}
	public static long getDP(int a, int b, int c, int d, int e){
		if(a < b || b < c || c < d || d < e) {
			return 0;
		}
		if(a < 0 || b < 0 || c < 0 || d < 0 || e < 0) {
			return 0;
		}
		if(dp[a][b][c][d][e] != 0) {
			return dp[a][b][c][d][e];
		}
		long result = 0;
		result += getDP(a-1, b, c, d, e);
		result += getDP(a, b-1, c, d, e);
		result += getDP(a, b, c-1, d, e);
		result += getDP(a, b, c, d-1, e);
		result += getDP(a, b, c, d, e-1);
		dp[a][b][c][d][e] = result;
		return result;
	}
}
