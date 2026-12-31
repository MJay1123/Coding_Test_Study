import java.util.*;
import java.io.*;

public class Main {
	static int N;
	static long[][] dp;
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		N = Integer.parseInt(br.readLine());
		dp = new long[N+1][3];
		for(int i=2; i<=N; i++) {
			if(i == 2) {
				dp[i][0] = 2;	// 출석
				dp[i][1] = 1;	// 결석 연속 1회
				dp[i][2] = 1;	// 결석 연속 2회
			} else {
				dp[i][0] = (dp[i-1][0] + dp[i-1][1] + dp[i-1][2]) % 1000000;
				dp[i][1] = dp[i-1][0];
				dp[i][2] = dp[i-1][1];
			}
		}
		long answer = 0;
		answer += get(N);
		for(int i=0; i<N; i++) {
			answer += (get(i) * get(N-1-i));
			answer %= 1000000;
		}
		bw.write(answer + "\n");
		bw.flush();
	}
	public static long get(int n) {
		if(n == 0) {
			return 1;
		}
		if(n == 1) {
			return 2;
		}
		return dp[n][0] + dp[n][1] + dp[n][2];
	}
}
