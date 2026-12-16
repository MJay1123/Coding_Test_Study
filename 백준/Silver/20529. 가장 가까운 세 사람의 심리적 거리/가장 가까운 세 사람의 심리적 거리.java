import java.util.*;
import java.io.*;

public class Main {
	static int N;
	static String[] mbti;
	static int answer;
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		StringBuilder sb = new StringBuilder();
		int T = Integer.parseInt(br.readLine());
		for(int tc=1; tc<=T; tc++) {
			N = Integer.parseInt(br.readLine());
			StringTokenizer st = new StringTokenizer(br.readLine());
			answer = 8;
			if(N >= 48) {
				answer = 0;
			} else {
				mbti = new String[N];
				for(int i=0; i<N; i++) {
					mbti[i] = st.nextToken();
				}
				int[] index = new int[3];
				combination(index, 0, 0);
			}
			sb.append(answer + "\n");
		}
		bw.write(sb.toString());
		bw.flush();
	}
	public static void combination(int[] index, int current, int depth) {
		if(depth == 3) {
			answer = Math.min(answer, getDistance(index));
			return;
		}
		if(current == N) {
			return;
		}
		index[depth] = current;
		combination(index, current+1, depth+1);
		combination(index, current+1, depth);
	}
	public static int getDistance(int[] index) {
		int result = 0;
		result += getDistance(mbti[index[0]], mbti[index[1]]);
		result += getDistance(mbti[index[0]], mbti[index[2]]);
		result += getDistance(mbti[index[1]], mbti[index[2]]);		
		return result;
	}
	public static int getDistance(String mbti1, String mbti2) {
		int result = 0;
		for(int i=0; i<4; i++) {
			if(mbti1.charAt(i) != mbti2.charAt(i)) {
				result++;
			}
		}
		return result;
	}
}
