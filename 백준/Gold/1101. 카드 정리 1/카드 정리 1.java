import java.util.*;
import java.io.*;

public class Main {
	static int N, M;	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		StringTokenizer st = new StringTokenizer(br.readLine());
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());
		int[][] cards = new int[N][M];
		for(int r=0; r<N; r++) {
			st = new StringTokenizer(br.readLine());
			for(int c=0; c<M; c++) {
				cards[r][c] = Integer.parseInt(st.nextToken());
			}
		}
		int[] color = new int[M];
		Arrays.fill(color, -1);
		int count = 0;
		for(int r=0; r<N; r++) {
			int index = checkBox(cards[r]);
			if(index == -2) {
				count++;
			} else if(index == -1) {
				continue;
			} else {
				if(color[index] == -1) {
					color[index] = r;
				} else {
					count++;
				}
			}
		}
		if(count == 0) {
			bw.write(0 + "\n");
		} else {
			bw.write(count-1 + "\n");
		}
		bw.flush();
		// N 1 ~ 50 M 1 ~ 50
	}
	public static int checkBox(int[] arr) {
		int colorCount = 0;
		int index = -1;
		for(int i=0; i<M; i++) {
			if(arr[i] > 0) {
				colorCount++;
				index = i;
				if(colorCount > 1) {
					return -2;
				}
			}
		}
		return index;
	}
}
